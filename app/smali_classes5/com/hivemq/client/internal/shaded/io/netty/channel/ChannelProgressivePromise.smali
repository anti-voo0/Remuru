.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
.super Ljava/lang/Object;
.source "ChannelProgressivePromise.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
        "Ljava/lang/Void;",
        ">;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressiveFuture;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;"
    }
.end annotation


# virtual methods
.method public abstract addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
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
.end method

.method public varargs abstract addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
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
.end method

.method public abstract await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method

.method public abstract awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
.end method

.method public abstract removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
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
.end method

.method public varargs abstract removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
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
.end method

.method public abstract setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
.end method

.method public abstract setProgress(JJ)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
.end method

.method public abstract setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
.end method

.method public abstract setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
.end method

.method public abstract sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method

.method public abstract syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
.end method

.method public abstract unvoid()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
.end method
