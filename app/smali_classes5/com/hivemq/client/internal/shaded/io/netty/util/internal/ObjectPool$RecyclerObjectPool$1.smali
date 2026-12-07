.class Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool$1;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;
.source "ObjectPool.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;

.field final synthetic val$creator:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool$1;->val$creator:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;

    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method protected newObject(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$Handle;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$Handle<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$RecyclerObjectPool$1;->val$creator:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;

    .line 3
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;->newObject(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
