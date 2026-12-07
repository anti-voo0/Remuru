.class Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$1;
.super Ljava/lang/Object;
.source "DefaultPromise.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->notifyListeners()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;)V

    .line 6
    return-void
.end method
