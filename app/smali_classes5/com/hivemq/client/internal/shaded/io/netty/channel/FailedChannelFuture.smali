.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;
.source "FailedChannelFuture.java"


# instance fields
.field private final cause:Ljava/lang/Throwable;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CompleteChannelFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 4
    const-string p1, "cause"

    .line 6
    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Ljava/lang/Throwable;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;->cause:Ljava/lang/Throwable;

    .line 14
    return-void
.end method


# virtual methods
.method public cause()Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;->cause:Ljava/lang/Throwable;

    .line 3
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

.method public sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;->cause:Ljava/lang/Throwable;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->throwException(Ljava/lang/Throwable;)V

    return-object p0
.end method

.method public bridge synthetic sync()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;->sync()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;->cause:Ljava/lang/Throwable;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->throwException(Ljava/lang/Throwable;)V

    return-object p0
.end method

.method public bridge synthetic syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/FailedChannelFuture;->syncUninterruptibly()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method
