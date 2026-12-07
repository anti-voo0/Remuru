.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
.super Ljava/lang/Object;
.source "ProgressivePromise.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
        "TV;>;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture<",
        "TV;>;"
    }
.end annotation


# virtual methods
.method public abstract addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-TV;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation
.end method

.method public varargs abstract addListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-TV;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation
.end method

.method public abstract await()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method

.method public abstract awaitUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation
.end method

.method public abstract removeListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-TV;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation
.end method

.method public varargs abstract removeListeners([Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
            "+",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "-TV;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation
.end method

.method public abstract setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation
.end method

.method public abstract setProgress(JJ)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation
.end method

.method public abstract setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation
.end method

.method public abstract sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method

.method public abstract syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise<",
            "TV;>;"
        }
    .end annotation
.end method

.method public abstract tryProgress(JJ)Z
.end method
