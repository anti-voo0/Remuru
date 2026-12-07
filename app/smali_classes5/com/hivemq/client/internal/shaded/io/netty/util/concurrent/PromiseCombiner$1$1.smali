.class Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1$1;
.super Ljava/lang/Object;
.source "PromiseCombiner.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;

.field final synthetic val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1$1;->val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1$1;->val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseCombiner$1;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    .line 8
    return-void
.end method
