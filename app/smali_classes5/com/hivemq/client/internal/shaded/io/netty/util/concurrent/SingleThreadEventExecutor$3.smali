.class Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$3;
.super Ljava/lang/Object;
.source "SingleThreadEventExecutor.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->removeShutdownHook(Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

.field final synthetic val$task:Ljava/lang/Runnable;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$3;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$3;->val$task:Ljava/lang/Runnable;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$3;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor;)Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/SingleThreadEventExecutor$3;->val$task:Ljava/lang/Runnable;

    .line 9
    invoke-interface {v0, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 12
    return-void
.end method
