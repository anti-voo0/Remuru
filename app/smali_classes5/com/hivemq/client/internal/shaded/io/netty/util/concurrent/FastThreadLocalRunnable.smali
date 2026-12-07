.class final Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocalRunnable;
.super Ljava/lang/Object;
.source "FastThreadLocalRunnable.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final runnable:Ljava/lang/Runnable;


# direct methods
.method private constructor <init>(Ljava/lang/Runnable;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "runnable"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Runnable;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocalRunnable;->runnable:Ljava/lang/Runnable;

    .line 14
    return-void
.end method

.method static wrap(Ljava/lang/Runnable;)Ljava/lang/Runnable;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocalRunnable;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocalRunnable;

    .line 8
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocalRunnable;-><init>(Ljava/lang/Runnable;)V

    .line 11
    return-object v0
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocalRunnable;->runnable:Ljava/lang/Runnable;

    .line 3
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->removeAll()V

    .line 14
    throw v0
.end method
