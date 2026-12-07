.class public Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultNameResolver;
.super Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetNameResolver;
.source "DefaultNameResolver.java"


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetNameResolver;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 4
    return-void
.end method


# virtual methods
.method protected doResolve(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Ljava/net/InetAddress;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SocketUtils;->addressByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    return-void

    .line 9
    :catch_0
    move-exception p1

    .line 10
    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 13
    return-void
.end method

.method protected doResolveAll(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "Ljava/util/List<",
            "Ljava/net/InetAddress;",
            ">;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SocketUtils;->allAddressesByName(Ljava/lang/String;)[Ljava/net/InetAddress;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-void

    .line 13
    :catch_0
    move-exception p1

    .line 14
    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 17
    return-void
.end method
