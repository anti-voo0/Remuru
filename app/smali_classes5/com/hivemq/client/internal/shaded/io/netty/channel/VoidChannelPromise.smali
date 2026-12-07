.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractFuture;
.source "VoidChannelPromise.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractFuture<",
        "Ljava/lang/Void;",
        ">;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;"
    }
.end annotation


# instance fields
.field private final channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field private final fireExceptionListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/AbstractFuture;-><init>()V

    .line 4
    const-string v0, "channel"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 11
    if-eqz p2, :cond_0

    .line 13
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise$1;

    .line 15
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;)V

    .line 18
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fireExceptionListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 20
    return-void

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fireExceptionListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 24
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fireException0(Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method private static fail()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "void future"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method private fireException0(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fireExceptionListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isRegistered()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 22
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;"
        }
    .end annotation

    .prologue
    .line 5
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fail()V

    return-object p0
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public varargs addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;"
        }
    .end annotation

    .prologue
    .line 5
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fail()V

    return-object p0
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public await()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 5
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v0

    if-nez v0, :cond_0

    return-object p0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    throw v0
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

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
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public await(J)Z
    .locals 0

    .prologue
    .line 8
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fail()V

    const/4 p1, 0x0

    return p1
.end method

.method public await(JLjava/util/concurrent/TimeUnit;)Z
    .locals 0

    .prologue
    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fail()V

    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
    .locals 0

    .prologue
    .line 5
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fail()V

    return-object p0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 1

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public awaitUninterruptibly(J)Z
    .locals 0

    .prologue
    .line 7
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fail()V

    const/4 p1, 0x0

    return p1
.end method

.method public awaitUninterruptibly(JLjava/util/concurrent/TimeUnit;)Z
    .locals 0

    .prologue
    .line 6
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fail()V

    const/4 p1, 0x0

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

.method public cause()Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    return-object v0
.end method

.method public bridge synthetic getNow()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->getNow()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method

.method public getNow()Ljava/lang/Void;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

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
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isSuccess()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public isVoid()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public varargs removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fireException0(Ljava/lang/Throwable;)V

    return-object p0
.end method

.method public bridge synthetic setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
    .locals 0

    .prologue
    .line 2
    return-object p0
.end method

.method public bridge synthetic setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 0

    .prologue
    .line 5
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object p1

    return-object p1
.end method

.method public setUncancellable()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
    .locals 0

    .prologue
    .line 5
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fail()V

    return-object p0
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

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
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
    .locals 0

    .prologue
    .line 5
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fail()V

    return-object p0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    .locals 1

    .prologue
    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    move-result-object v0

    return-object v0
.end method

.method public tryFailure(Ljava/lang/Throwable;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fireException0(Ljava/lang/Throwable;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    return p1
.end method

.method public trySuccess()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public bridge synthetic trySuccess(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 3
    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->trySuccess(Ljava/lang/Void;)Z

    move-result p1

    return p1
.end method

.method public trySuccess(Ljava/lang/Void;)Z
    .locals 0

    .prologue
    .line 2
    const/4 p1, 0x0

    return p1
.end method

.method public unvoid()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;->fireExceptionListener:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 15
    :cond_0
    return-object v0
.end method
