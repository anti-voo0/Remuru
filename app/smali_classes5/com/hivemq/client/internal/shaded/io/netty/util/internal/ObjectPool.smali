.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
.super Ljava/lang/Object;
.source "ObjectPool.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static newPool(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator<",
            "TT;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;

    .line 3
    const-string v1, "creator"

    .line 5
    invoke-static {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;

    .line 11
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)V

    .line 14
    return-object v0
.end method


# virtual methods
.method public abstract get()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method
