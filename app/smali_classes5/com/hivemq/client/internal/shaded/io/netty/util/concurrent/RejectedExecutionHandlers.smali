.class public final Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers;
.super Ljava/lang/Object;
.source "RejectedExecutionHandlers.java"


# static fields
.field private static final REJECT:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers;->REJECT:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static backoff(IJLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;
    .locals 1

    .prologue
    .line 1
    const-string v0, "retries"

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositive(ILjava/lang/String;)I

    .line 6
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 9
    move-result-wide p1

    .line 10
    new-instance p3, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers$2;

    .line 12
    invoke-direct {p3, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers$2;-><init>(IJ)V

    .line 15
    return-object p3
.end method

.method public static reject()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandlers;->REJECT:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/RejectedExecutionHandler;

    .line 3
    return-object v0
.end method
