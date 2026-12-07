.class final Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$1;
.super Ljava/lang/Object;
.source "ThreadExecutorMap.java"

# interfaces
.implements Ljava/util/concurrent/Executor;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap;->apply(Ljava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Ljava/util/concurrent/Executor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$eventExecutor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

.field final synthetic val$executor:Ljava/util/concurrent/Executor;


# direct methods
.method constructor <init>(Ljava/util/concurrent/Executor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$1;->val$executor:Ljava/util/concurrent/Executor;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$1;->val$eventExecutor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public execute(Ljava/lang/Runnable;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$1;->val$executor:Ljava/util/concurrent/Executor;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$1;->val$eventExecutor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 5
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap;->apply(Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Ljava/lang/Runnable;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    return-void
.end method
