.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetNameResolver;
.super Lcom/hivemq/client/internal/shaded/io/netty/resolver/SimpleNameResolver;
.source "InetNameResolver.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/resolver/SimpleNameResolver<",
        "Ljava/net/InetAddress;",
        ">;"
    }
.end annotation


# instance fields
.field private volatile addressResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver<",
            "Ljava/net/InetSocketAddress;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/SimpleNameResolver;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 4
    return-void
.end method


# virtual methods
.method public asAddressResolver()Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver<",
            "Ljava/net/InetSocketAddress;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetNameResolver;->addressResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;

    .line 3
    if-nez v0, :cond_1

    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetNameResolver;->addressResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;

    .line 8
    if-nez v0, :cond_0

    .line 10
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;

    .line 12
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/SimpleNameResolver;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetSocketAddressResolver;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Lcom/hivemq/client/internal/shaded/io/netty/resolver/NameResolver;)V

    .line 19
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetNameResolver;->addressResolver:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit p0

    .line 25
    return-object v0

    .line 26
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw v0

    .line 28
    :cond_1
    return-object v0
.end method
