.class Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;
.super Ljava/lang/Object;
.source "DefaultPromise.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->notifyProgressiveListeners(JJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;

.field final synthetic val$array:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericProgressiveFutureListener;

.field final synthetic val$progress:J

.field final synthetic val$self:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;

.field final synthetic val$total:J


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericProgressiveFutureListener;JJ)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;->val$self:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;->val$array:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericProgressiveFutureListener;

    .line 7
    iput-wide p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;->val$progress:J

    .line 9
    iput-wide p6, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;->val$total:J

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;->val$self:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;->val$array:[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericProgressiveFutureListener;

    .line 5
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;->val$progress:J

    .line 7
    iget-wide v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise$3;->val$total:J

    .line 9
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressiveFuture;[Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericProgressiveFutureListener;JJ)V

    .line 12
    return-void
.end method
