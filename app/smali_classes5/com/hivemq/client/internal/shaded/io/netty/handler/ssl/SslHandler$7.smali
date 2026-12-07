.class Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;
.super Ljava/lang/Object;
.source "SslHandler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->applyHandshakeTimeout()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

.field final synthetic val$handshakeTimeoutMillis:J

.field final synthetic val$localHandshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;J)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;->val$localHandshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 5
    iput-wide p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;->val$handshakeTimeoutMillis:J

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;->val$localHandshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeTimeoutException;

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    const-string v2, "handshake timed out after "

    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;->val$handshakeTimeoutMillis:J

    .line 21
    const-string v4, "ms"

    .line 23
    invoke-static {v1, v2, v3, v4}, Landroid/support/v4/media/session/b;->a(Ljava/lang/StringBuilder;JLjava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeTimeoutException;-><init>(Ljava/lang/String;)V

    .line 30
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;->val$localHandshakePromise:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;

    .line 32
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_1

    .line 38
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 40
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 43
    move-result-object v1

    .line 44
    const/4 v2, 0x1

    .line 45
    invoke-static {v1, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->handleHandshakeFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception v1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 53
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 56
    move-result-object v2

    .line 57
    invoke-static {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$2300(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 60
    return-void

    .line 61
    :goto_1
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$7;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 63
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 66
    move-result-object v3

    .line 67
    invoke-static {v2, v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$2300(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 70
    throw v1
.end method
