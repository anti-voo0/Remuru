.class abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;
.source "CompleteChannelFuture.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture<",
        "Ljava/lang/Void;",
        ">;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;"
    }
.end annotation


# instance fields
.field private final channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;


# direct methods
.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 4
    const-string p2, "channel"

    .line 6
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 14
    return-void
.end method


# virtual methods
.method public addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    return-object p0
.end method

.method public bridge synthetic addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public varargs addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    return-object p0
.end method

.method public bridge synthetic addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic await()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    return-object v0
.end method

.method protected executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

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

.method public bridge synthetic getNow()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->getNow()Ljava/lang/Void;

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

.method public isVoid()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    return-object p0
.end method

.method public bridge synthetic removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public varargs removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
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
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    return-object p0
.end method

.method public bridge synthetic removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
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
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method
