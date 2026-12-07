.class final Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
.source "ObjectPool.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "RecyclerObjectPool"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final recycler:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;-><init>()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool$1;

    .line 6
    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)V

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;->recycler:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;

    .line 11
    return-void
.end method


# virtual methods
.method public get()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;->recycler:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
