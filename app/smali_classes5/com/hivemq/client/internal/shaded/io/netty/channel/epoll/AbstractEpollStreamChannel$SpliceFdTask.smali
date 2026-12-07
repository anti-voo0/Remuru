.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;
.source "AbstractEpollStreamChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "SpliceFdTask"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private final fd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

.field private offset:I

.field private final promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;IILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 3
    invoke-direct {p0, p1, p4, p5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->fd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 8
    iput-object p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 10
    iput p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->offset:I

    .line 12
    return-void
.end method


# virtual methods
.method public spliceIn(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;)Z
    .locals 13

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->len:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 11
    return v1

    .line 12
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->pipe()[Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 15
    move-result-object v0

    .line 16
    const/4 v2, 0x0

    .line 17
    aget-object v3, v0, v2

    .line 19
    aget-object v4, v0, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 21
    :try_start_1
    invoke-virtual {p0, v4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->spliceIn(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;)I

    .line 24
    move-result p1

    .line 25
    if-lez p1, :cond_2

    .line 27
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->len:I

    .line 29
    const v5, 0x7fffffff

    .line 32
    if-eq v0, v5, :cond_1

    .line 34
    sub-int/2addr v0, p1

    .line 35
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->len:I

    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    move-object p1, v0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 44
    move-result v5

    .line 45
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->fd:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;

    .line 47
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 50
    move-result v8

    .line 51
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->offset:I

    .line 53
    int-to-long v9, v0

    .line 54
    int-to-long v11, p1

    .line 55
    const-wide/16 v6, -0x1

    .line 57
    invoke-static/range {v5 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->splice(IJIJJ)I

    .line 60
    move-result v0

    .line 61
    iget v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->offset:I

    .line 63
    add-int/2addr v5, v0

    .line 64
    iput v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->offset:I

    .line 66
    sub-int/2addr p1, v0

    .line 67
    if-gtz p1, :cond_1

    .line 69
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->len:I

    .line 71
    if-nez p1, :cond_2

    .line 73
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 75
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    :try_start_2
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;)V

    .line 81
    invoke-static {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;)V

    .line 84
    return v1

    .line 85
    :catchall_1
    move-exception v0

    .line 86
    move-object p1, v0

    .line 87
    goto :goto_2

    .line 88
    :cond_2
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;)V

    .line 91
    invoke-static {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;)V

    .line 94
    return v2

    .line 95
    :goto_1
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;)V

    .line 98
    invoke-static {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$700(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;)V

    .line 101
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 102
    :goto_2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceFdTask;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 104
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 107
    return v1
.end method
