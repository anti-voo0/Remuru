.class public Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;
.super Lcom/hivemq/client/internal/shaded/io/netty/resolver/AbstractAddressResolver;
.source "InetSocketAddressResolver.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AbstractAddressResolver<",
        "Ljava/net/InetSocketAddress;",
        ">;"
    }
.end annotation


# instance fields
.field final nameResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver<",
            "Ljava/net/InetAddress;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;",
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver<",
            "Ljava/net/InetAddress;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Ljava/net/InetSocketAddress;

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AbstractAddressResolver;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Class;)V

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;->nameResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;

    .line 8
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;->nameResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;->close()V

    .line 6
    return-void
.end method

.method protected doIsResolved(Ljava/net/InetSocketAddress;)Z
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->isUnresolved()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method protected bridge synthetic doIsResolved(Ljava/net/SocketAddress;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/net/InetSocketAddress;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;->doIsResolved(Ljava/net/InetSocketAddress;)Z

    move-result p1

    return p1
.end method

.method protected doResolve(Ljava/net/InetSocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/InetSocketAddress;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Ljava/net/InetSocketAddress;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;->nameResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;

    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;->resolve(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    move-result-object v0

    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver$1;

    invoke-direct {v1, p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;Ljava/net/InetSocketAddress;)V

    .line 3
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    return-void
.end method

.method protected bridge synthetic doResolve(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/net/InetSocketAddress;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;->doResolve(Ljava/net/InetSocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V

    return-void
.end method

.method protected doResolveAll(Ljava/net/InetSocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/InetSocketAddress;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Ljava/util/List<",
            "Ljava/net/InetSocketAddress;",
            ">;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;->nameResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;

    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getHostName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;->resolveAll(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    move-result-object v0

    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver$2;

    invoke-direct {v1, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;Ljava/net/InetSocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V

    .line 3
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    return-void
.end method

.method protected bridge synthetic doResolveAll(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/net/InetSocketAddress;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;->doResolveAll(Ljava/net/InetSocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V

    return-void
.end method
