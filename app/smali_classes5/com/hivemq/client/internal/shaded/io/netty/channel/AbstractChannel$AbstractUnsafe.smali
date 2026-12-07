.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
.super Ljava/lang/Object;
.source "AbstractChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x404
    name = "AbstractUnsafe"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private inFlush0:Z

.field private neverRegistered:Z

.field private volatile outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

.field private recvHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 8
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)V

    .line 11
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->neverRegistered:Z

    .line 16
    return-void
.end method

.method static synthetic access$1000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->fireChannelInactiveAndDeregister(Z)V

    .line 4
    return-void
.end method

.method static synthetic access$1100(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Ljava/lang/Runnable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->invokeLater(Ljava/lang/Runnable;)V

    .line 4
    return-void
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->register0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method static synthetic access$900(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->doClose0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method private assertEventLoop()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;Ljava/nio/channels/ClosedChannelException;Z)V
    .locals 9

    .prologue
    .line 5
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setUncancellable()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 7
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    move-result-object p2

    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->isDone()Z

    move-result p2

    if-eqz p2, :cond_1

    .line 8
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-void

    .line 9
    :cond_1
    instance-of p2, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    if-nez p2, :cond_2

    .line 10
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    move-result-object p2

    new-instance p3, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$4;

    invoke-direct {p3, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$4;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    invoke-virtual {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    :cond_2
    return-void

    .line 11
    :cond_3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$802(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Z)Z

    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    move-result v8

    .line 13
    iget-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 15
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->prepareToClose()Ljava/util/concurrent/Executor;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 16
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;

    move-object v2, p0

    move-object v3, p1

    move-object v5, p2

    move-object v7, p3

    move v6, p4

    invoke-direct/range {v1 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Ljava/lang/Throwable;ZLjava/nio/channels/ClosedChannelException;Z)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    :cond_4
    move-object v2, p0

    move-object v3, p1

    move-object v5, p2

    move-object v7, p3

    move v6, p4

    .line 17
    :try_start_0
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->doClose0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v4, :cond_5

    .line 18
    invoke-virtual {v4, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->failFlushed(Ljava/lang/Throwable;Z)V

    .line 19
    invoke-virtual {v4, v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->close(Ljava/nio/channels/ClosedChannelException;)V

    .line 20
    :cond_5
    iget-boolean p1, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->inFlush0:Z

    if-eqz p1, :cond_6

    .line 21
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$6;

    invoke-direct {p1, p0, v8}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$6;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Z)V

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->invokeLater(Ljava/lang/Runnable;)V

    return-void

    .line 22
    :cond_6
    invoke-direct {p0, v8}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->fireChannelInactiveAndDeregister(Z)V

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    if-eqz v4, :cond_7

    .line 23
    invoke-virtual {v4, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->failFlushed(Ljava/lang/Throwable;Z)V

    .line 24
    invoke-virtual {v4, v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->close(Ljava/nio/channels/ClosedChannelException;)V

    .line 25
    :cond_7
    throw p1
.end method

.method private closeOutboundBufferForShutdown(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->failFlushed(Ljava/lang/Throwable;Z)V

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->close(Ljava/lang/Throwable;Z)V

    .line 9
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelOutputShutdownEvent;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelOutputShutdownEvent;

    .line 11
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 14
    return-void
.end method

.method private deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V
    .locals 1

    .prologue
    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setUncancellable()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 5
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    return-void

    .line 6
    :cond_1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;

    invoke-direct {v0, p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$7;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;ZLcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->invokeLater(Ljava/lang/Runnable;)V

    return-void
.end method

.method private doClose0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doClose()V

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 8
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;->setClosed()Z

    .line 15
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 22
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;->setClosed()Z

    .line 29
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 32
    return-void
.end method

.method private fireChannelInactiveAndDeregister(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 4
    move-result-object v0

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    invoke-direct {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V

    .line 21
    return-void
.end method

.method private invokeLater(Ljava/lang/Runnable;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-void

    .line 11
    :catch_0
    move-exception p1

    .line 12
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 15
    move-result-object v0

    .line 16
    const-string v1, "Can\'t invoke task later as EventLoop rejected it"

    .line 18
    invoke-interface {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    return-void
.end method

.method private newClosedChannelException(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/nio/channels/ClosedChannelException;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 3
    invoke-static {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/StacklessClosedChannelException;->newInstance(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/StacklessClosedChannelException;

    .line 6
    move-result-object p2

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 12
    :cond_0
    return-object p2
.end method

.method private register0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 3

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setUncancellable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->ensureOpen(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->neverRegistered:Z

    .line 16
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 18
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doRegister()V

    .line 21
    const/4 v1, 0x0

    .line 22
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->neverRegistered:Z

    .line 24
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$002(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Z)Z

    .line 30
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 32
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->invokeHandlerAddedIfNeeded()V

    .line 39
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 42
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 44
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 51
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 53
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_2

    .line 59
    if-eqz v0, :cond_1

    .line 61
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 63
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 70
    return-void

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 75
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 78
    move-result-object v0

    .line 79
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_2

    .line 85
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->beginRead()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 88
    return-void

    .line 89
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeForcibly()V

    .line 92
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 94
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;->setClosed()Z

    .line 101
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 104
    :cond_2
    :goto_1
    return-void
.end method

.method private shutdownOutput(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V
    .locals 3

    .prologue
    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setUncancellable()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    if-nez v0, :cond_1

    .line 5
    new-instance p2, Ljava/nio/channels/ClosedChannelException;

    invoke-direct {p2}, Ljava/nio/channels/ClosedChannelException;-><init>()V

    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    return-void

    :cond_1
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 7
    const-string v1, "Channel output shutdown"

    if-nez p2, :cond_2

    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelOutputShutdownException;

    invoke-direct {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelOutputShutdownException;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelOutputShutdownException;

    invoke-direct {v2, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelOutputShutdownException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p2, v2

    .line 8
    :goto_0
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doShutdownOutput()V

    .line 9
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    move-result-object p1

    invoke-direct {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeOutboundBufferForShutdown(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Ljava/lang/Throwable;)V

    return-void

    :catchall_0
    move-exception v1

    .line 11
    :try_start_1
    invoke-interface {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 12
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    move-result-object p1

    invoke-direct {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeOutboundBufferForShutdown(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Ljava/lang/Throwable;)V

    :goto_1
    return-void

    :catchall_1
    move-exception p1

    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    move-result-object v1

    invoke-direct {p0, v1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeOutboundBufferForShutdown(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Ljava/lang/Throwable;)V

    .line 13
    throw p1
.end method


# virtual methods
.method protected final annotateConnectException(Ljava/lang/Throwable;Ljava/net/SocketAddress;)Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Ljava/net/ConnectException;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AnnotatedConnectException;

    .line 7
    check-cast p1, Ljava/net/ConnectException;

    .line 9
    invoke-direct {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AnnotatedConnectException;-><init>(Ljava/net/ConnectException;Ljava/net/SocketAddress;)V

    .line 12
    return-object v0

    .line 13
    :cond_0
    instance-of v0, p1, Ljava/net/NoRouteToHostException;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AnnotatedNoRouteToHostException;

    .line 19
    check-cast p1, Ljava/net/NoRouteToHostException;

    .line 21
    invoke-direct {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AnnotatedNoRouteToHostException;-><init>(Ljava/net/NoRouteToHostException;Ljava/net/SocketAddress;)V

    .line 24
    return-object v0

    .line 25
    :cond_1
    instance-of v0, p1, Ljava/net/SocketException;

    .line 27
    if-eqz v0, :cond_2

    .line 29
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AnnotatedSocketException;

    .line 31
    check-cast p1, Ljava/net/SocketException;

    .line 33
    invoke-direct {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AnnotatedSocketException;-><init>(Ljava/net/SocketException;Ljava/net/SocketAddress;)V

    .line 36
    return-object v0

    .line 37
    :cond_2
    return-object p1
.end method

.method public final beginRead()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 6
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doBeginRead()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-void

    .line 10
    :catch_0
    move-exception v0

    .line 11
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$8;

    .line 13
    invoke-direct {v1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$8;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Ljava/lang/Exception;)V

    .line 16
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->invokeLater(Ljava/lang/Runnable;)V

    .line 19
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 26
    return-void
.end method

.method public final bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    .line 4
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setUncancellable()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_3

    .line 10
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->ensureOpen(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 19
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 21
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 24
    move-result-object v1

    .line 25
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_BROADCAST:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 27
    invoke-interface {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    instance-of v0, p1, Ljava/net/InetSocketAddress;

    .line 39
    if-eqz v0, :cond_1

    .line 41
    move-object v0, p1

    .line 42
    check-cast v0, Ljava/net/InetSocketAddress;

    .line 44
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Ljava/net/InetAddress;->isAnyLocalAddress()Z

    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_1

    .line 54
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->isWindows()Z

    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_1

    .line 60
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->maybeSuperUser()Z

    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_1

    .line 66
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 69
    move-result-object v0

    .line 70
    new-instance v1, Ljava/lang/StringBuilder;

    .line 72
    const-string v2, "A non-root user can\'t receive a broadcast packet if the socket is not bound to a wildcard address; binding to a non-wildcard address ("

    .line 74
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    const-string v2, ") anyway as requested."

    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    move-result-object v1

    .line 89
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;)V

    .line 92
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 94
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 97
    move-result v0

    .line 98
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 100
    invoke-virtual {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doBind(Ljava/net/SocketAddress;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    if-nez v0, :cond_2

    .line 105
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 107
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_2

    .line 113
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$2;

    .line 115
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;)V

    .line 118
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->invokeLater(Ljava/lang/Runnable;)V

    .line 121
    :cond_2
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 124
    return-void

    .line 125
    :catchall_0
    move-exception p1

    .line 126
    invoke-virtual {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 129
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeIfClosed()V

    .line 132
    :cond_3
    :goto_0
    return-void
.end method

.method public close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    .line 2
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    const-string v1, "close(ChannelPromise)"

    .line 3
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/StacklessClosedChannelException;->newInstance(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/StacklessClosedChannelException;

    move-result-object v0

    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p1, v0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;Ljava/nio/channels/ClosedChannelException;Z)V

    return-void
.end method

.method public final closeForcibly()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 6
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doClose()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-void

    .line 10
    :catch_0
    move-exception v0

    .line 11
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 14
    move-result-object v1

    .line 15
    const-string v2, "Failed to close a channel."

    .line 17
    invoke-interface {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    return-void
.end method

.method protected final closeIfClosed()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isOpen()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 17
    return-void
.end method

.method public final deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Z)V

    return-void
.end method

.method public final disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    .line 4
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setUncancellable()Z

    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 13
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 16
    move-result v0

    .line 17
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 19
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doDisconnect()V

    .line 22
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$602(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;

    .line 28
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 30
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$702(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 37
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 43
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$3;

    .line 45
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;)V

    .line 48
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->invokeLater(Ljava/lang/Runnable;)V

    .line 51
    :cond_1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 54
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeIfClosed()V

    .line 57
    return-void

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 62
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeIfClosed()V

    .line 65
    return-void
.end method

.method protected final ensureOpen(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isOpen()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 13
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$1200(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Ljava/lang/Throwable;

    .line 16
    move-result-object v0

    .line 17
    const-string v1, "ensureOpen(ChannelPromise)"

    .line 19
    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->newClosedChannelException(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/nio/channels/ClosedChannelException;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 26
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method public final flush()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 6
    if-nez v0, :cond_0

    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->addFlush()V

    .line 12
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->flush0()V

    .line 15
    return-void
.end method

.method protected flush0()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->inFlush0:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_2

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 8
    if-eqz v0, :cond_5

    .line 10
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->isEmpty()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 16
    goto :goto_2

    .line 17
    :cond_1
    const/4 v1, 0x1

    .line 18
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->inFlush0:Z

    .line 20
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 22
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x0

    .line 27
    if-nez v2, :cond_4

    .line 29
    :try_start_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->isEmpty()Z

    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_3

    .line 35
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 37
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isOpen()Z

    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_2

    .line 43
    new-instance v2, Ljava/nio/channels/NotYetConnectedException;

    .line 45
    invoke-direct {v2}, Ljava/nio/channels/NotYetConnectedException;-><init>()V

    .line 48
    invoke-virtual {v0, v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->failFlushed(Ljava/lang/Throwable;Z)V

    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 56
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$1200(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Ljava/lang/Throwable;

    .line 59
    move-result-object v1

    .line 60
    const-string v2, "flush0()"

    .line 62
    invoke-direct {p0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->newClosedChannelException(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/nio/channels/ClosedChannelException;

    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->failFlushed(Ljava/lang/Throwable;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    :cond_3
    :goto_0
    iput-boolean v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->inFlush0:Z

    .line 71
    return-void

    .line 72
    :goto_1
    iput-boolean v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->inFlush0:Z

    .line 74
    throw v0

    .line 75
    :cond_4
    :try_start_1
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 77
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doWrite(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 80
    iput-boolean v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->inFlush0:Z

    .line 82
    return-void

    .line 83
    :catchall_1
    move-exception v0

    .line 84
    :try_start_2
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->handleWriteError(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 87
    iput-boolean v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->inFlush0:Z

    .line 89
    goto :goto_2

    .line 90
    :catchall_2
    move-exception v0

    .line 91
    iput-boolean v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->inFlush0:Z

    .line 93
    throw v0

    .line 94
    :cond_5
    :goto_2
    return-void
.end method

.method protected final handleWriteError(Ljava/lang/Throwable;)V
    .locals 4

    .prologue
    .line 1
    instance-of v0, p1, Ljava/io/IOException;

    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "flush0()"

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 10
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoClose()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 22
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$1202(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 25
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 28
    move-result-object v0

    .line 29
    invoke-direct {p0, p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->newClosedChannelException(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/nio/channels/ClosedChannelException;

    .line 32
    move-result-object v2

    .line 33
    invoke-direct {p0, v0, p1, v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;Ljava/nio/channels/ClosedChannelException;Z)V

    .line 36
    return-void

    .line 37
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 40
    move-result-object v0

    .line 41
    invoke-direct {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->shutdownOutput(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    return-void

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 48
    invoke-static {v3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$1202(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 51
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 54
    move-result-object v3

    .line 55
    invoke-direct {p0, p1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->newClosedChannelException(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/nio/channels/ClosedChannelException;

    .line 58
    move-result-object p1

    .line 59
    invoke-direct {p0, v3, v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;Ljava/nio/channels/ClosedChannelException;Z)V

    .line 62
    return-void
.end method

.method public final localAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->localAddress0()Ljava/net/SocketAddress;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 3
    return-object v0
.end method

.method protected prepareToClose()Ljava/util/concurrent/Executor;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->recvHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getRecvByteBufAllocator()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;->newHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->recvHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->recvHandle:Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    .line 23
    return-object v0
.end method

.method public final register(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 3

    .prologue
    .line 1
    const-string v0, "eventLoop"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 8
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->isRegistered()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    const-string v0, "registered to an event loop already"

    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 27
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->isCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)Z

    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 33
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    const-string v1, "incompatible event loop type: "

    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    move-result-object p1

    .line 49
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    invoke-interface {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 55
    return-void

    .line 56
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 58
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$102(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 61
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 67
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->register0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 70
    return-void

    .line 71
    :cond_2
    :try_start_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$1;

    .line 73
    invoke-direct {v0, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 76
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    return-void

    .line 80
    :catchall_0
    move-exception p1

    .line 81
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 84
    move-result-object v0

    .line 85
    const-string v1, "Force-closing a channel whose registration task was not accepted by an event loop: {}"

    .line 87
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 89
    invoke-interface {v0, v1, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->closeForcibly()V

    .line 95
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 97
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;->setClosed()Z

    .line 104
    invoke-virtual {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 107
    return-void
.end method

.method public final remoteAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->remoteAddress0()Ljava/net/SocketAddress;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected final safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, "Failed to mark a promise as failure because it\'s done already: {}"

    .line 17
    invoke-interface {v0, v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 20
    :cond_0
    return-void
.end method

.method protected final safeSetSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->trySuccess()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, "Failed to mark a promise as success because it is done already: {}"

    .line 17
    invoke-interface {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;)V

    .line 20
    :cond_0
    return-void
.end method

.method public final shutdownOutput(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->shutdownOutput(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$1300(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public final write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    const-string v0, "write(Object, ChannelPromise)"

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->assertEventLoop()V

    .line 6
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 8
    if-nez v1, :cond_0

    .line 10
    :try_start_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 15
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$1200(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Ljava/lang/Throwable;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->newClosedChannelException(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/nio/channels/ClosedChannelException;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 30
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$1200(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Ljava/lang/Throwable;

    .line 33
    move-result-object v1

    .line 34
    invoke-direct {p0, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->newClosedChannelException(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/nio/channels/ClosedChannelException;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 41
    throw p1

    .line 42
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 44
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->filterOutboundMessage(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 50
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->estimatorHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 57
    move-result-object v0

    .line 58
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;->size(Ljava/lang/Object;)I

    .line 61
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 62
    if-gez v0, :cond_1

    .line 64
    const/4 v0, 0x0

    .line 65
    :cond_1
    invoke-virtual {v1, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->addMessage(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 68
    return-void

    .line 69
    :catchall_1
    move-exception v0

    .line 70
    :try_start_2
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 73
    invoke-virtual {p0, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 76
    return-void

    .line 77
    :catchall_2
    move-exception p1

    .line 78
    invoke-virtual {p0, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->safeSetFailure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 81
    throw p1
.end method
