.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;
.source "AbstractEpollStreamChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "SpliceInChannelTask"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private final ch:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 3
    invoke-direct {p0, p1, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->ch:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 8
    return-void
.end method


# virtual methods
.method public operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->isSuccess()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    :cond_0
    return-void
.end method

.method public bridge synthetic operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V

    return-void
.end method

.method public spliceIn(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;)Z
    .locals 8

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->len:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 11
    return v1

    .line 12
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->ch:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 14
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 17
    move-result-object v0

    .line 18
    const/4 v2, 0x0

    .line 19
    if-nez v0, :cond_1

    .line 21
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->pipe()[Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 24
    move-result-object v0

    .line 25
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->ch:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 27
    aget-object v4, v0, v2

    .line 29
    invoke-static {v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$602(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 32
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->ch:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 34
    aget-object v0, v0, v1

    .line 36
    invoke-static {v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$502(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 39
    move-result-object v0

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    :goto_0
    invoke-virtual {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->spliceIn(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;)I

    .line 46
    move-result p1

    .line 47
    if-lez p1, :cond_4

    .line 49
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->len:I

    .line 51
    const v3, 0x7fffffff

    .line 54
    if-eq v0, v3, :cond_2

    .line 56
    sub-int/2addr v0, p1

    .line 57
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->len:I

    .line 59
    :cond_2
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->len:I

    .line 61
    if-nez v0, :cond_3

    .line 63
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->ch:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 68
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 71
    move-result-object v0

    .line 72
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 75
    move-result-object v0

    .line 76
    :goto_1
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 78
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->isAutoRead()Z

    .line 85
    move-result v3

    .line 86
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->ch:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 88
    invoke-virtual {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 91
    move-result-object v4

    .line 92
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceOutTask;

    .line 94
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 96
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->ch:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 98
    invoke-direct {v5, v6, v7, p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceOutTask;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;IZ)V

    .line 101
    invoke-interface {v4, v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 104
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->ch:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 106
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 109
    move-result-object p1

    .line 110
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->flush()V

    .line 113
    if-eqz v3, :cond_4

    .line 115
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 118
    move-result p1

    .line 119
    if-nez p1, :cond_4

    .line 121
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInChannelTask;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 123
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    .line 130
    :cond_4
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->len:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    if-nez p1, :cond_5

    .line 134
    return v1

    .line 135
    :cond_5
    return v2

    .line 136
    :goto_2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 138
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 141
    return v1
.end method
