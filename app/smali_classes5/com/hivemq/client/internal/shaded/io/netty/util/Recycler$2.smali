.class Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$2;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;
.source "Recycler.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method protected initialValue()Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;

    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;

    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;)I

    move-result v1

    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;

    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;)I

    move-result v2

    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;

    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler;)I

    move-result v3

    invoke-direct {v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;-><init>(III)V

    return-object v0
.end method

.method protected bridge synthetic initialValue()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$2;->initialValue()Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;

    move-result-object v0

    return-object v0
.end method

.method protected onRemoval(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool<",
            "TT;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->onRemoval(Ljava/lang/Object;)V

    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue;

    move-result-object v0

    const/4 v1, 0x0

    .line 4
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;->access$402(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue;

    .line 5
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;->access$502(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;Ljava/lang/Thread;)Ljava/lang/Thread;

    .line 6
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/shaded/org/jctools/queues/MessagePassingQueue;->clear()V

    return-void
.end method

.method protected bridge synthetic onRemoval(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$2;->onRemoval(Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$LocalPool;)V

    return-void
.end method
