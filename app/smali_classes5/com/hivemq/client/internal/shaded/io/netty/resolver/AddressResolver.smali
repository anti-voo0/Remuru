.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;
.super Ljava/lang/Object;
.source "AddressResolver.java"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/net/SocketAddress;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/io/Closeable;",
        "Ljava/lang/AutoCloseable;"
    }
.end annotation


# virtual methods
.method public abstract close()V
.end method

.method public abstract isResolved(Ljava/net/SocketAddress;)Z
.end method

.method public abstract isSupported(Ljava/net/SocketAddress;)Z
.end method

.method public abstract resolve(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/SocketAddress;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract resolve(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/SocketAddress;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "TT;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract resolveAll(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/SocketAddress;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation
.end method

.method public abstract resolveAll(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/SocketAddress;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Ljava/util/List<",
            "TT;>;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation
.end method
