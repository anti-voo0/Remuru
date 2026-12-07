.class Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;
.super Ljava/lang/Object;
.source "PromiseCombiner.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
        "*>;>;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->operationComplete0(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    .line 4
    return-void
.end method

.method private operationComplete0(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->access$204(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)I

    .line 6
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->isSuccess()Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 14
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)Ljava/lang/Throwable;

    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 20
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 22
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 25
    move-result-object p1

    .line 26
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->access$302(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 29
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 31
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)I

    .line 34
    move-result p1

    .line 35
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 37
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)I

    .line 40
    move-result v0

    .line 41
    if-ne p1, v0, :cond_1

    .line 43
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 45
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 48
    move-result-object p1

    .line 49
    if-eqz p1, :cond_1

    .line 51
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 53
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->access$600(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)Z

    .line 56
    :cond_1
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->operationComplete0(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;

    .line 19
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1$1;

    .line 25
    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    .line 28
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 31
    return-void
.end method
