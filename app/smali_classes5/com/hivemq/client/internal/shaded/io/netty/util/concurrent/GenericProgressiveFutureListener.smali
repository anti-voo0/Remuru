.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericProgressiveFutureListener;
.super Ljava/lang/Object;
.source "GenericProgressiveFutureListener.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<F::",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture<",
        "*>;>",
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
        "TF;>;"
    }
.end annotation


# virtual methods
.method public abstract operationProgressed(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;JJ)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TF;JJ)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
