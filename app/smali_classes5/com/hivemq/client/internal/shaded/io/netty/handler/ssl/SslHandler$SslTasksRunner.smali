.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;
.super Ljava/lang/Object;
.source "SslHandler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "SslTasksRunner"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private final inUnwrap:Z

.field private final runCompleteTask:Ljava/lang/Runnable;

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner$1;

    .line 8
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;)V

    .line 11
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->runCompleteTask:Ljava/lang/Runnable;

    .line 13
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->inUnwrap:Z

    .line 15
    return-void
.end method

.method static synthetic access$2000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->resumeOnEventExecutor()V

    .line 4
    return-void
.end method

.method static synthetic access$2100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->safeExceptionCaught(Ljava/lang/Throwable;)V

    .line 4
    return-void
.end method

.method private handleException(Ljava/lang/Throwable;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 14
    move-result v1

    .line 15
    const/16 v2, 0x80

    .line 17
    if-eqz v1, :cond_0

    .line 19
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 21
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1400(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;I)V

    .line 24
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->safeExceptionCaught(Ljava/lang/Throwable;)V

    .line 27
    return-void

    .line 28
    :cond_0
    :try_start_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner$3;

    .line 30
    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;Ljava/lang/Throwable;)V

    .line 33
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    return-void

    .line 37
    :catch_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 39
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1400(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;I)V

    .line 42
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 44
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 47
    move-result-object v0

    .line 48
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 51
    return-void
.end method

.method private resumeOnEventExecutor()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    const/16 v1, 0x80

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1400(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;I)V

    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 10
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Ljavax/net/ssl/SSLEngine;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$11;->$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus:[I

    .line 20
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 23
    move-result v0

    .line 24
    aget v0, v1, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    const/4 v1, 0x1

    .line 27
    if-eq v0, v1, :cond_5

    .line 29
    const/4 v1, 0x2

    .line 30
    if-eq v0, v1, :cond_3

    .line 32
    const/4 v1, 0x3

    .line 33
    if-eq v0, v1, :cond_3

    .line 35
    const/4 v1, 0x4

    .line 36
    if-eq v0, v1, :cond_1

    .line 38
    const/4 v1, 0x5

    .line 39
    if-ne v0, v1, :cond_0

    .line 41
    :try_start_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 43
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1800(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)I
    :try_end_1
    .catch Ljavax/net/ssl/SSLException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    :try_start_2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->tryDecodeAgain()V

    .line 53
    return-void

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    goto/16 :goto_2

    .line 57
    :catch_0
    move-exception v0

    .line 58
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 60
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 63
    move-result-object v2

    .line 64
    invoke-static {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 67
    goto :goto_3

    .line 68
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 70
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 73
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 74
    :cond_1
    :try_start_3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 76
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 79
    move-result-object v1

    .line 80
    const/4 v2, 0x0

    .line 81
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)Z

    .line 84
    move-result v0

    .line 85
    if-nez v0, :cond_2

    .line 87
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->inUnwrap:Z

    .line 89
    if-eqz v0, :cond_2

    .line 91
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 93
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 96
    move-result-object v1

    .line 97
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1800(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)I

    .line 100
    goto :goto_0

    .line 101
    :catchall_1
    move-exception v0

    .line 102
    goto :goto_1

    .line 103
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 105
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 108
    move-result-object v1

    .line 109
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 112
    :try_start_4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->tryDecodeAgain()V

    .line 115
    return-void

    .line 116
    :goto_1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->taskError(Ljava/lang/Throwable;)V

    .line 119
    goto :goto_3

    .line 120
    :cond_3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 122
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1600(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 125
    :try_start_5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 127
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 130
    move-result-object v1

    .line 131
    iget-boolean v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->inUnwrap:Z

    .line 133
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1700(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Z)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 136
    :try_start_6
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->inUnwrap:Z

    .line 138
    if-eqz v0, :cond_4

    .line 140
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 142
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 145
    move-result-object v1

    .line 146
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1800(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)I

    .line 149
    :cond_4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 151
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 154
    move-result-object v1

    .line 155
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 158
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->tryDecodeAgain()V

    .line 161
    return-void

    .line 162
    :catchall_2
    move-exception v0

    .line 163
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->taskError(Ljava/lang/Throwable;)V

    .line 166
    goto :goto_3

    .line 167
    :cond_5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 169
    invoke-static {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1500(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 172
    return-void

    .line 173
    :goto_2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->safeExceptionCaught(Ljava/lang/Throwable;)V

    .line 176
    :goto_3
    return-void
.end method

.method private safeExceptionCaught(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->wrapIfNeeded(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 18
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 25
    return-void
.end method

.method private taskError(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->inUnwrap:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 7
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->safeExceptionCaught(Ljava/lang/Throwable;)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 22
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 25
    move-result-object v1

    .line 26
    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 29
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 31
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 38
    return-void
.end method

.method private tryDecodeAgain()V
    .locals 3

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 14
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 17
    move-result-object v1

    .line 18
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1300(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    :try_start_1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->safeExceptionCaught(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 28
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 31
    move-result-object v1

    .line 32
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1300(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 35
    return-void

    .line 36
    :catchall_1
    move-exception v0

    .line 37
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 39
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 41
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 44
    move-result-object v2

    .line 45
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$1300(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 48
    throw v0
.end method

.method private wrapIfNeeded(Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->inUnwrap:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-object p1

    .line 6
    :cond_0
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    return-object p1

    .line 11
    :cond_1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;

    .line 13
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderException;-><init>(Ljava/lang/Throwable;)V

    .line 16
    return-object v0
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Ljavax/net/ssl/SSLEngine;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->getDelegatedTask()Ljava/lang/Runnable;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/AsyncRunnable;

    .line 16
    if-eqz v1, :cond_1

    .line 18
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/AsyncRunnable;

    .line 20
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->runCompleteTask:Ljava/lang/Runnable;

    .line 22
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/AsyncRunnable;->run(Ljava/lang/Runnable;)V

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 31
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->runComplete()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    return-void

    .line 35
    :goto_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->handleException(Ljava/lang/Throwable;)V

    .line 38
    :goto_1
    return-void
.end method

.method runComplete()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner$2;

    .line 13
    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler$SslTasksRunner;)V

    .line 16
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    return-void
.end method
