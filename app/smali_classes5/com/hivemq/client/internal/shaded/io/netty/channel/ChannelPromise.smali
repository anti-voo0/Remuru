.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
.super Ljava/lang/Object;
.source "ChannelPromise.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# virtual methods
.method public abstract addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-",
            "Ljava/lang/Void;",
            ">;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;"
        }
    .end annotation
.end method

.method public varargs abstract addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-",
            "Ljava/lang/Void;",
            ">;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;"
        }
    .end annotation
.end method

.method public abstract await()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method

.method public abstract awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
.end method

.method public abstract channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
.end method

.method public abstract removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-",
            "Ljava/lang/Void;",
            ">;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;"
        }
    .end annotation
.end method

.method public varargs abstract removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-",
            "Ljava/lang/Void;",
            ">;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;"
        }
    .end annotation
.end method

.method public abstract setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
.end method

.method public abstract setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
.end method

.method public abstract setSuccess(Ljava/lang/Void;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
.end method

.method public abstract sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method

.method public abstract syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
.end method

.method public abstract trySuccess()Z
.end method

.method public abstract unvoid()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
.end method
