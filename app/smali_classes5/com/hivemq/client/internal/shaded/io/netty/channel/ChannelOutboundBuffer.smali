.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;
.super Ljava/lang/Object;
.source "ChannelOutboundBuffer.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$MessageProcessor;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z

.field static final CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD:I

.field private static final NIO_BUFFERS:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
            "[",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private static final TOTAL_PENDING_SIZE_UPDATER:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicLongFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private static final UNWRITABLE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field private volatile fireChannelWritabilityChangedTask:Ljava/lang/Runnable;

.field private flushed:I

.field private flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

.field private inFail:Z

.field private nioBufferCount:I

.field private nioBufferSize:J

.field private tailEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

.field private volatile totalPendingSize:J

.field private unflushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

.field private volatile unwritable:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "com.hivemq.client.internal.shaded.io.netty.transport.outboundBufferEntrySizeOverhead"

    .line 3
    const/16 v1, 0x60

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 8
    move-result v0

    .line 9
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD:I

    .line 11
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 13
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 16
    move-result-object v1

    .line 17
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 19
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$1;

    .line 21
    invoke-direct {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$1;-><init>()V

    .line 24
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->NIO_BUFFERS:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 26
    const-string v1, "totalPendingSize"

    .line 28
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 31
    move-result-object v1

    .line 32
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->TOTAL_PENDING_SIZE_UPDATER:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 34
    const-string v1, "unwritable"

    .line 36
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->UNWRITABLE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 42
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    return-void
.end method

.method private clearNioBuffers()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->nioBufferCount:I

    .line 3
    if-lez v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->nioBufferCount:I

    .line 8
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->NIO_BUFFERS:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    .line 10
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get()Ljava/lang/Object;

    .line 13
    move-result-object v2

    .line 14
    check-cast v2, [Ljava/lang/Object;

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static {v2, v1, v0, v3}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    .line 20
    :cond_0
    return-void
.end method

.method private clearUserDefinedWritability(I)V
    .locals 3

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->writabilityMask(I)I

    .line 4
    move-result p1

    .line 5
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unwritable:I

    .line 7
    or-int v1, v0, p1

    .line 9
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->UNWRITABLE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 11
    invoke-virtual {v2, p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 17
    if-nez v0, :cond_1

    .line 19
    if-eqz v1, :cond_1

    .line 21
    const/4 p1, 0x1

    .line 22
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->fireChannelWritabilityChanged(Z)V

    .line 25
    :cond_1
    return-void
.end method

.method private decrementPendingOutboundBytes(JZZ)V
    .locals 2

    .prologue
    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->TOTAL_PENDING_SIZE_UPDATER:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    neg-long p1, p1

    invoke-virtual {v0, p0, p1, p2}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->addAndGet(Ljava/lang/Object;J)J

    move-result-wide p1

    if-eqz p4, :cond_1

    .line 3
    iget-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    invoke-interface {p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    move-result-object p4

    invoke-interface {p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getWriteBufferLowWaterMark()I

    move-result p4

    int-to-long v0, p4

    cmp-long p1, p1, v0

    if-gez p1, :cond_1

    .line 4
    invoke-direct {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->setWritable(Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method private static expandNioBufferArray([Ljava/nio/ByteBuffer;II)[Ljava/nio/ByteBuffer;
    .locals 1

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    :cond_0
    shl-int/lit8 v0, v0, 0x1

    .line 4
    if-ltz v0, :cond_1

    .line 6
    if-gt p1, v0, :cond_0

    .line 8
    new-array p1, v0, [Ljava/nio/ByteBuffer;

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-static {p0, v0, p1, v0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    return-object p1

    .line 15
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 20
    throw p0
.end method

.method private fireChannelWritabilityChanged(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 6
    move-result-object v0

    .line 7
    if-eqz p1, :cond_1

    .line 9
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->fireChannelWritabilityChangedTask:Ljava/lang/Runnable;

    .line 11
    if-nez p1, :cond_0

    .line 13
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$2;

    .line 15
    invoke-direct {p1, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)V

    .line 18
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->fireChannelWritabilityChangedTask:Ljava/lang/Runnable;

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 22
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 29
    return-void

    .line 30
    :cond_1
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 33
    return-void
.end method

.method private incrementPendingOutboundBytes(JZ)V
    .locals 2

    .prologue
    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->TOTAL_PENDING_SIZE_UPDATER:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    invoke-virtual {v0, p0, p1, p2}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->addAndGet(Ljava/lang/Object;J)J

    move-result-wide p1

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    move-result-object v0

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getWriteBufferHighWaterMark()I

    move-result v0

    int-to-long v0, v0

    cmp-long p1, p1, v0

    if-lez p1, :cond_1

    .line 4
    invoke-direct {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->setUnwritable(Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method private isFlushedEntry(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;)Z
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unflushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 5
    if-eq p1, v0, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method private static nioBuffers(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;[Ljava/nio/ByteBuffer;II)I
    .locals 2

    .prologue
    .line 23
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->bufs:[Ljava/nio/ByteBuffer;

    if-nez v0, :cond_0

    .line 24
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBuffers()[Ljava/nio/ByteBuffer;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->bufs:[Ljava/nio/ByteBuffer;

    :cond_0
    const/4 p0, 0x0

    .line 25
    :goto_0
    array-length p1, v0

    if-ge p0, p1, :cond_3

    if-ge p3, p4, :cond_3

    .line 26
    aget-object p1, v0, p0

    if-nez p1, :cond_1

    goto :goto_2

    .line 27
    :cond_1
    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v1, p3, 0x1

    .line 28
    aput-object p1, p2, p3

    move p3, v1

    :goto_1
    add-int/lit8 p0, p0, 0x1

    goto :goto_0

    :cond_3
    :goto_2
    return p3
.end method

.method private remove0(Ljava/lang/Throwable;Z)Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->clearNioBuffers()V

    .line 9
    return v1

    .line 10
    :cond_0
    iget-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    .line 12
    iget-object v3, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 14
    iget v4, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->pendingSize:I

    .line 16
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->removeEntry(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;)V

    .line 19
    iget-boolean v5, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->cancelled:Z

    .line 21
    if-nez v5, :cond_1

    .line 23
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    .line 26
    invoke-static {v3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->safeFail(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    .line 29
    int-to-long v2, v4

    .line 30
    invoke-direct {p0, v2, v3, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->decrementPendingOutboundBytes(JZZ)V

    .line 33
    :cond_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->unguardedRecycle()V

    .line 36
    const/4 p1, 0x1

    .line 37
    return p1
.end method

.method private removeEntry(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;)V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushed:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushed:I

    .line 7
    if-nez v0, :cond_1

    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 12
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->tailEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 14
    if-ne p1, v1, :cond_0

    .line 16
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->tailEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 18
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unflushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 23
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 25
    return-void
.end method

.method private static safeFail(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    :goto_0
    invoke-static {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PromiseNotificationUtil;->tryFailure(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;Ljava/lang/Throwable;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V

    .line 12
    return-void
.end method

.method private static safeSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    move-object v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 10
    :goto_0
    invoke-static {p0, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PromiseNotificationUtil;->trySuccess(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V

    .line 13
    return-void
.end method

.method private setUnwritable(Z)V
    .locals 3

    .prologue
    .line 1
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unwritable:I

    .line 3
    or-int/lit8 v1, v0, 0x1

    .line 5
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->UNWRITABLE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 7
    invoke-virtual {v2, p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    if-nez v0, :cond_1

    .line 15
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->fireChannelWritabilityChanged(Z)V

    .line 18
    :cond_1
    return-void
.end method

.method private setUserDefinedWritability(I)V
    .locals 3

    .prologue
    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->writabilityMask(I)I

    move-result p1

    not-int p1, p1

    .line 4
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unwritable:I

    and-int v1, v0, p1

    .line 5
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->UNWRITABLE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v2, p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    move-result v2

    if-eqz v2, :cond_0

    if-eqz v0, :cond_1

    if-nez v1, :cond_1

    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->fireChannelWritabilityChanged(Z)V

    :cond_1
    return-void
.end method

.method private setWritable(Z)V
    .locals 3

    .prologue
    .line 1
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unwritable:I

    .line 3
    and-int/lit8 v1, v0, -0x2

    .line 5
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->UNWRITABLE_UPDATER:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 7
    invoke-virtual {v2, p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->compareAndSet(Ljava/lang/Object;II)Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    if-nez v1, :cond_1

    .line 17
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->fireChannelWritabilityChanged(Z)V

    .line 20
    :cond_1
    return-void
.end method

.method private static total(Ljava/lang/Object;)J
    .locals 2

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 10
    move-result p0

    .line 11
    int-to-long v0, p0

    .line 12
    return-wide v0

    .line 13
    :cond_0
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;

    .line 19
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/FileRegion;->count()J

    .line 22
    move-result-wide v0

    .line 23
    return-wide v0

    .line 24
    :cond_1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 26
    if-eqz v0, :cond_2

    .line 28
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;

    .line 30
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 37
    move-result p0

    .line 38
    int-to-long v0, p0

    .line 39
    return-wide v0

    .line 40
    :cond_2
    const-wide/16 v0, -0x1

    .line 42
    return-wide v0
.end method

.method private static writabilityMask(I)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p0, v0, :cond_0

    .line 4
    const/16 v1, 0x1f

    .line 6
    if-gt p0, v1, :cond_0

    .line 8
    shl-int p0, v0, p0

    .line 10
    return p0

    .line 11
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 13
    const-string v1, "index: "

    .line 15
    const-string v2, " (expected: 1~31)"

    .line 17
    invoke-static {v1, p0, v2}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object p0

    .line 21
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    throw v0
.end method


# virtual methods
.method public addFlush()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unflushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 7
    if-nez v1, :cond_0

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 11
    :cond_0
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushed:I

    .line 13
    const/4 v2, 0x1

    .line 14
    add-int/2addr v1, v2

    .line 15
    iput v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushed:I

    .line 17
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 19
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->setUncancellable()Z

    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 25
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->cancel()I

    .line 28
    move-result v1

    .line 29
    int-to-long v3, v1

    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-direct {p0, v3, v4, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->decrementPendingOutboundBytes(JZZ)V

    .line 34
    :cond_1
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 36
    if-nez v0, :cond_0

    .line 38
    const/4 v0, 0x0

    .line 39
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unflushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 41
    :cond_2
    return-void
.end method

.method public addMessage(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->total(Ljava/lang/Object;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p1, p2, v0, v1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->newInstance(Ljava/lang/Object;IJLcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 8
    move-result-object p1

    .line 9
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->tailEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 11
    if-nez p2, :cond_0

    .line 13
    const/4 p2, 0x0

    .line 14
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iput-object p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 19
    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->tailEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 21
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unflushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 23
    if-nez p2, :cond_1

    .line 25
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unflushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 27
    :cond_1
    iget p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->pendingSize:I

    .line 29
    int-to-long p1, p1

    .line 30
    const/4 p3, 0x0

    .line 31
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->incrementPendingOutboundBytes(JZ)V

    .line 34
    return-void
.end method

.method public bytesBeforeUnwritable()J
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getWriteBufferHighWaterMark()I

    .line 10
    move-result v0

    .line 11
    int-to-long v0, v0

    .line 12
    iget-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->totalPendingSize:J

    .line 14
    sub-long/2addr v0, v2

    .line 15
    const-wide/16 v2, 0x1

    .line 17
    add-long/2addr v0, v2

    .line 18
    const-wide/16 v2, 0x0

    .line 20
    cmp-long v4, v0, v2

    .line 22
    if-lez v4, :cond_0

    .line 24
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->isWritable()Z

    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 30
    return-wide v0

    .line 31
    :cond_0
    return-wide v2
.end method

.method public bytesBeforeWritable()J
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->totalPendingSize:J

    .line 3
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getWriteBufferLowWaterMark()I

    .line 12
    move-result v2

    .line 13
    int-to-long v2, v2

    .line 14
    sub-long/2addr v0, v2

    .line 15
    const-wide/16 v2, 0x1

    .line 17
    add-long/2addr v0, v2

    .line 18
    const-wide/16 v2, 0x0

    .line 20
    cmp-long v4, v0, v2

    .line 22
    if-lez v4, :cond_1

    .line 24
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->isWritable()Z

    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-wide v0

    .line 32
    :cond_1
    :goto_0
    return-wide v2
.end method

.method close(Ljava/lang/Throwable;Z)V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->inFail:Z

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    move-result-object v0

    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$3;

    invoke-direct {v1, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$3;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Ljava/lang/Throwable;Z)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->inFail:Z

    if-nez p2, :cond_2

    .line 4
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isOpen()Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "close() must be invoked after the channel is closed."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_5

    const/4 p2, 0x0

    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unflushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    :goto_1
    if-eqz v0, :cond_4

    .line 8
    iget v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->pendingSize:I

    .line 9
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->TOTAL_PENDING_SIZE_UPDATER:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    neg-int v1, v1

    int-to-long v3, v1

    invoke-virtual {v2, p0, v3, v4}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->addAndGet(Ljava/lang/Object;J)J

    .line 10
    iget-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->cancelled:Z

    if-nez v1, :cond_3

    .line 11
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    .line 12
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    invoke-static {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->safeFail(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;)V

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    .line 13
    :cond_3
    :goto_2
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->unguardedRecycleAndGetNext()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 14
    :cond_4
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->inFail:Z

    .line 15
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->clearNioBuffers()V

    return-void

    .line 16
    :goto_3
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->inFail:Z

    .line 17
    throw p1

    .line 18
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "close() must be invoked after all flushed writes are handled."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method close(Ljava/nio/channels/ClosedChannelException;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->close(Ljava/lang/Throwable;Z)V

    return-void
.end method

.method public current()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    .line 9
    return-object v0
.end method

.method public currentProgress()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const-wide/16 v0, 0x0

    .line 7
    return-wide v0

    .line 8
    :cond_0
    iget-wide v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->progress:J

    .line 10
    return-wide v0
.end method

.method decrementPendingOutboundBytes(J)V
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->decrementPendingOutboundBytes(JZZ)V

    return-void
.end method

.method failFlushed(Ljava/lang/Throwable;Z)V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->inFail:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    :try_start_0
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->inFail:Z

    .line 10
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->remove0(Ljava/lang/Throwable;Z)Z

    .line 13
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-nez v0, :cond_1

    .line 16
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->inFail:Z

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->inFail:Z

    .line 22
    throw p1
.end method

.method public forEachFlushedMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$MessageProcessor;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "processor"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 8
    if-nez v0, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->cancelled:Z

    .line 13
    if-nez v1, :cond_1

    .line 15
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    .line 17
    invoke-interface {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$MessageProcessor;->processMessage(Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 26
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->isFlushedEntry(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;)Z

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 32
    :goto_0
    return-void
.end method

.method public getUserDefinedWritability(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unwritable:I

    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->writabilityMask(I)I

    .line 6
    move-result p1

    .line 7
    and-int/2addr p1, v0

    .line 8
    if-nez p1, :cond_0

    .line 10
    const/4 p1, 0x1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method incrementPendingOutboundBytes(J)V
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->incrementPendingOutboundBytes(JZ)V

    return-void
.end method

.method public isEmpty()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushed:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public isWritable()Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->unwritable:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public nioBufferCount()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->nioBufferCount:I

    .line 3
    return v0
.end method

.method public nioBufferSize()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->nioBufferSize:J

    .line 3
    return-wide v0
.end method

.method public nioBuffers()[Ljava/nio/ByteBuffer;
    .locals 3

    .prologue
    const v0, 0x7fffffff

    const-wide/32 v1, 0x7fffffff

    .line 1
    invoke-virtual {p0, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->nioBuffers(IJ)[Ljava/nio/ByteBuffer;

    move-result-object v0

    return-object v0
.end method

.method public nioBuffers(IJ)[Ljava/nio/ByteBuffer;
    .locals 13

    .prologue
    .line 2
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/InternalThreadLocalMap;->get()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/InternalThreadLocalMap;

    move-result-object v0

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->NIO_BUFFERS:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->get(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/InternalThreadLocalMap;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/nio/ByteBuffer;

    .line 4
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    .line 5
    :goto_0
    invoke-direct {p0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->isFlushedEntry(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;)Z

    move-result v6

    if-eqz v6, :cond_6

    iget-object v6, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    instance-of v7, v6, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    if-eqz v7, :cond_6

    .line 6
    iget-boolean v7, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->cancelled:Z

    if-nez v7, :cond_5

    .line 7
    check-cast v6, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 8
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    move-result v7

    .line 9
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    move-result v8

    sub-int/2addr v8, v7

    if-lez v8, :cond_5

    int-to-long v9, v8

    sub-long v11, p2, v9

    cmp-long v11, v11, v3

    if-gez v11, :cond_0

    if-eqz v5, :cond_0

    goto :goto_2

    :cond_0
    add-long/2addr v3, v9

    .line 10
    iget v9, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->count:I

    const/4 v10, -0x1

    if-ne v9, v10, :cond_1

    .line 11
    invoke-virtual {v6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    move-result v9

    iput v9, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->count:I

    :cond_1
    add-int v10, v5, v9

    .line 12
    invoke-static {p1, v10}, Ljava/lang/Math;->min(II)I

    move-result v10

    .line 13
    array-length v11, v1

    if-le v10, v11, :cond_2

    .line 14
    invoke-static {v1, v10, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->expandNioBufferArray([Ljava/nio/ByteBuffer;II)[Ljava/nio/ByteBuffer;

    move-result-object v1

    .line 15
    sget-object v10, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->NIO_BUFFERS:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;

    invoke-virtual {v10, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;->set(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/InternalThreadLocalMap;Ljava/lang/Object;)V

    :cond_2
    const/4 v10, 0x1

    if-ne v9, v10, :cond_4

    .line 16
    iget-object v9, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->buf:Ljava/nio/ByteBuffer;

    if-nez v9, :cond_3

    .line 17
    invoke-virtual {v6, v7, v8}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    move-result-object v9

    iput-object v9, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->buf:Ljava/nio/ByteBuffer;

    :cond_3
    add-int/lit8 v6, v5, 0x1

    .line 18
    aput-object v9, v1, v5

    move v5, v6

    goto :goto_1

    .line 19
    :cond_4
    invoke-static {v2, v6, v1, v5, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->nioBuffers(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;[Ljava/nio/ByteBuffer;II)I

    move-result v5

    :goto_1
    if-lt v5, p1, :cond_5

    goto :goto_2

    .line 20
    :cond_5
    iget-object v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    goto :goto_0

    .line 21
    :cond_6
    :goto_2
    iput v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->nioBufferCount:I

    .line 22
    iput-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->nioBufferSize:J

    return-object v1
.end method

.method public progress(J)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    .line 3
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 5
    iget-wide v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->progress:J

    .line 7
    add-long/2addr v2, p1

    .line 8
    iput-wide v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->progress:J

    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    move-result-object p1

    .line 14
    const-class p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 16
    if-eq p1, p2, :cond_2

    .line 18
    const-class p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;

    .line 20
    if-ne p1, p2, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of p1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;

    .line 25
    if-eqz p1, :cond_1

    .line 27
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelProgressivePromise;

    .line 29
    iget-wide p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->total:J

    .line 31
    invoke-virtual {v1, v2, v3, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultProgressivePromise;->tryProgress(JJ)Z

    .line 34
    return-void

    .line 35
    :cond_1
    instance-of p1, v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    .line 37
    if-eqz p1, :cond_2

    .line 39
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    .line 41
    iget-wide p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->total:J

    .line 43
    invoke-interface {v1, v2, v3, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/ProgressivePromise;->tryProgress(JJ)Z

    .line 46
    :cond_2
    :goto_0
    return-void
.end method

.method public recycle()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public remove()Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushedEntry:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->clearNioBuffers()V

    return v1

    .line 3
    :cond_0
    iget-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->msg:Ljava/lang/Object;

    .line 4
    iget-object v3, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 5
    iget v4, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->pendingSize:I

    .line 6
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->removeEntry(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;)V

    .line 7
    iget-boolean v5, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->cancelled:Z

    const/4 v6, 0x1

    if-nez v5, :cond_1

    .line 8
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    .line 9
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->safeSuccess(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    int-to-long v2, v4

    .line 10
    invoke-direct {p0, v2, v3, v1, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->decrementPendingOutboundBytes(JZZ)V

    .line 11
    :cond_1
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$Entry;->unguardedRecycle()V

    return v6
.end method

.method public remove(Ljava/lang/Throwable;)Z
    .locals 1

    .prologue
    const/4 v0, 0x1

    .line 12
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->remove0(Ljava/lang/Throwable;Z)Z

    move-result p1

    return p1
.end method

.method public removeBytes(J)V
    .locals 7

    .prologue
    .line 1
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->current()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 7
    if-nez v1, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 19
    move-result v2

    .line 20
    sub-int/2addr v2, v1

    .line 21
    int-to-long v2, v2

    .line 22
    cmp-long v4, v2, p1

    .line 24
    const-wide/16 v5, 0x0

    .line 26
    if-gtz v4, :cond_2

    .line 28
    cmp-long v0, p1, v5

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-virtual {p0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->progress(J)V

    .line 35
    sub-long/2addr p1, v2

    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->remove()Z

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    cmp-long v2, p1, v5

    .line 42
    if-eqz v2, :cond_3

    .line 44
    long-to-int v2, p1

    .line 45
    add-int/2addr v1, v2

    .line 46
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 49
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->progress(J)V

    .line 52
    :cond_3
    :goto_1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->clearNioBuffers()V

    .line 55
    return-void
.end method

.method public setUserDefinedWritability(IZ)V
    .locals 0

    .prologue
    if-eqz p2, :cond_0

    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->setUserDefinedWritability(I)V

    return-void

    .line 2
    :cond_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->clearUserDefinedWritability(I)V

    return-void
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->flushed:I

    .line 3
    return v0
.end method

.method public totalPendingWriteBytes()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->totalPendingSize:J

    .line 3
    return-wide v0
.end method
