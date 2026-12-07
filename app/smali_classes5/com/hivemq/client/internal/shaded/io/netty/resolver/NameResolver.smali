.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;
.super Ljava/lang/Object;
.source "NameResolver.java"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/io/Closeable;",
        "Ljava/lang/AutoCloseable;"
    }
.end annotation


# virtual methods
.method public abstract close()V
.end method

.method public abstract resolve(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract resolve(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "TT;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract resolveAll(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation
.end method

.method public abstract resolveAll(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Ljava/util/List<",
            "TT;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation
.end method
