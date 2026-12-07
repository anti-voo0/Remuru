.class final Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$3;
.super Ljava/lang/Object;
.source "ThreadExecutorMap.java"

# interfaces
.implements Ljava/util/concurrent/ThreadFactory;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap;->apply(Ljava/util/concurrent/ThreadFactory;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Ljava/util/concurrent/ThreadFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$eventExecutor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

.field final synthetic val$threadFactory:Ljava/util/concurrent/ThreadFactory;


# direct methods
.method constructor <init>(Ljava/util/concurrent/ThreadFactory;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$3;->val$threadFactory:Ljava/util/concurrent/ThreadFactory;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$3;->val$eventExecutor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$3;->val$threadFactory:Ljava/util/concurrent/ThreadFactory;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap$3;->val$eventExecutor:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 5
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThreadExecutorMap;->apply(Ljava/lang/Runnable;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Ljava/lang/Runnable;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Ljava/util/concurrent/ThreadFactory;->newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
