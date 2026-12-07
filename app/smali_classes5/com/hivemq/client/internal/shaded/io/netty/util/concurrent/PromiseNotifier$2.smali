.class final Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier$2;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier;
.source "PromiseNotifier.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier;->cascade(ZLcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;


# direct methods
.method varargs constructor <init>(Z[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 0

    .prologue
    .line 1
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier$2;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier$2;->val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 5
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier;-><init>(Z[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;)V

    .line 8
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier$2;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {p1}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier$2;->val$future:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 18
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/PromiseNotifier;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V

    .line 21
    return-void
.end method
