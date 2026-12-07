.class public final Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FailedFuture;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;
.source "FailedFuture.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture<",
        "TV;>;"
    }
.end annotation


# instance fields
.field private final cause:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/CompleteFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 4
    const-string p1, "cause"

    .line 6
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Throwable;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FailedFuture;->cause:Ljava/lang/Throwable;

    .line 14
    return-void
.end method


# virtual methods
.method public cause()Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FailedFuture;->cause:Ljava/lang/Throwable;

    .line 3
    return-object v0
.end method

.method public getNow()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public isSuccess()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FailedFuture;->cause:Ljava/lang/Throwable;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->throwException(Ljava/lang/Throwable;)V

    .line 6
    return-object p0
.end method

.method public syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FailedFuture;->cause:Ljava/lang/Throwable;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->throwException(Ljava/lang/Throwable;)V

    .line 6
    return-object p0
.end method
