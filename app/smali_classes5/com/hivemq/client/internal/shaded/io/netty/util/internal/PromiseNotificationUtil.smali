.class public final Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PromiseNotificationUtil;
.super Ljava/lang/Object;
.source "PromiseNotificationUtil.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static tryCancel(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "*>;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_1

    .line 8
    if-eqz p1, :cond_1

    .line 10
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    const-string v0, "Failed to cancel promise because it has succeeded already: {}"

    .line 18
    invoke-interface {p1, v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    return-void

    .line 22
    :cond_0
    const-string v1, "Failed to cancel promise because it has failed already: {}, unnotified cause:"

    .line 24
    invoke-interface {p1, v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 27
    :cond_1
    return-void
.end method

.method public static tryFailure(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "*>;",
            "Ljava/lang/Throwable;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    if-eqz p2, :cond_1

    .line 9
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    const-string v0, "Failed to mark a promise as failure because it has succeeded already: {}"

    .line 17
    invoke-interface {p2, v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    return-void

    .line 21
    :cond_0
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 27
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ThrowableUtil;->stackTraceToString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 30
    move-result-object v0

    .line 31
    filled-new-array {p0, v0, p1}, [Ljava/lang/Object;

    .line 34
    move-result-object p0

    .line 35
    const-string p1, "Failed to mark a promise as failure because it has failed already: {}, unnotified cause: {}"

    .line 37
    invoke-interface {p2, p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 40
    :cond_1
    return-void
.end method

.method public static trySuccess(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise<",
            "-TV;>;TV;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->trySuccess(Ljava/lang/Object;)Z

    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_1

    .line 7
    if-eqz p2, :cond_1

    .line 9
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 12
    move-result-object p1

    .line 13
    if-nez p1, :cond_0

    .line 15
    const-string p1, "Failed to mark a promise as success because it has succeeded already: {}"

    .line 17
    invoke-interface {p2, p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    return-void

    .line 21
    :cond_0
    const-string v0, "Failed to mark a promise as success because it has failed already: {}, unnotified cause:"

    .line 23
    invoke-interface {p2, v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    :cond_1
    return-void
.end method
