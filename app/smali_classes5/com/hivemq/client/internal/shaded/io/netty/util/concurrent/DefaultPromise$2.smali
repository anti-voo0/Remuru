.class final Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$2;
.super Ljava/lang/Object;
.source "DefaultPromise.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->notifyListenerWithStackOverFlowProtection(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

.field final synthetic val$listener:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$2;->val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$2;->val$listener:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$2;->val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$2;->val$listener:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)V

    .line 8
    return-void
.end method
