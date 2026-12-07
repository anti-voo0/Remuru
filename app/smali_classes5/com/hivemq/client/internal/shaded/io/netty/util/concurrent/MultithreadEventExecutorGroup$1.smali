.class Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup$1;
.super Ljava/lang/Object;
.source "MultithreadEventExecutorGroup.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;-><init>(ILjava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutorChooserFactory;[Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FutureListener<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "Ljava/lang/Object;",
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
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;

    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;

    .line 13
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;)[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 16
    move-result-object v0

    .line 17
    array-length v0, v0

    .line 18
    if-ne p1, v0, :cond_0

    .line 20
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;

    .line 22
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/MultithreadEventExecutorGroup;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 25
    move-result-object p1

    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setSuccess(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 30
    :cond_0
    return-void
.end method
