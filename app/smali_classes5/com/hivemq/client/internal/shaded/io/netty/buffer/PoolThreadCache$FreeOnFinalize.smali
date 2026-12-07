.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$FreeOnFinalize;
.super Ljava/lang/Object;
.source "PoolThreadCache.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "FreeOnFinalize"
.end annotation


# instance fields
.field private final cache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$FreeOnFinalize;->cache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$FreeOnFinalize;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;)V

    return-void
.end method


# virtual methods
.method protected finalize()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->finalize()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$FreeOnFinalize;->cache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 7
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;->free(Z)V

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache$FreeOnFinalize;->cache:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;

    .line 14
    invoke-virtual {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PoolThreadCache;->free(Z)V

    .line 17
    throw v1
.end method
