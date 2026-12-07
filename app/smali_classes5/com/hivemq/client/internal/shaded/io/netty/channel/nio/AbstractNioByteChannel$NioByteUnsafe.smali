.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;
.source "AbstractNioByteChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4
    name = "NioByteUnsafe"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;


# direct methods
.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;)V

    .line 6
    return-void
.end method

.method private closeOnRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;->isInputShutdown0()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 11
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 23
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;->shutdownInput()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 26
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownEvent;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownEvent;

    .line 28
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 31
    return-void

    .line 32
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 39
    return-void

    .line 40
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 42
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;)Z

    .line 45
    move-result v0

    .line 46
    if-nez v0, :cond_2

    .line 48
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 50
    const/4 v1, 0x1

    .line 51
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;->access$102(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;Z)Z

    .line 54
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownReadComplete;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/ChannelInputShutdownReadComplete;

    .line 56
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 59
    :cond_2
    return-void
.end method

.method private handleReadException(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Throwable;ZLcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;)V
    .locals 2

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->readPending:Z

    .line 14
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 21
    :cond_1
    :goto_0
    invoke-interface {p5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->readComplete()V

    .line 24
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 27
    invoke-interface {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 30
    if-nez p4, :cond_3

    .line 32
    instance-of p2, p3, Ljava/lang/OutOfMemoryError;

    .line 34
    if-nez p2, :cond_3

    .line 36
    instance-of p2, p3, Ljava/io/IOException;

    .line 38
    if-eqz p2, :cond_2

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    return-void

    .line 42
    :cond_3
    :goto_1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->closeOnRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)V

    .line 45
    return-void
.end method


# virtual methods
.method public final read()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 6
    move-result-object v1

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 9
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;->shouldBreakReadReady(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 17
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->clearReadPending()V

    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 23
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 26
    move-result-object v3

    .line 27
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getAllocator()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    .line 34
    move-result-object v7

    .line 35
    invoke-interface {v7, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->reset(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 38
    :cond_1
    const/4 v2, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    :try_start_0
    invoke-interface {v7, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 43
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 44
    :try_start_1
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 46
    invoke-virtual {v6, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;->doReadBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 49
    move-result v6

    .line 50
    invoke-interface {v7, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->lastBytesRead(I)V

    .line 53
    invoke-interface {v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->lastBytesRead()I

    .line 56
    move-result v6

    .line 57
    const/4 v8, 0x1

    .line 58
    if-gtz v6, :cond_4

    .line 60
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 63
    :try_start_2
    invoke-interface {v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->lastBytesRead()I

    .line 66
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 67
    if-gez v0, :cond_2

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    move v8, v2

    .line 71
    :goto_0
    if-eqz v8, :cond_3

    .line 73
    :try_start_3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 75
    iput-boolean v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->readPending:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 77
    goto :goto_1

    .line 78
    :catchall_0
    move-exception v0

    .line 79
    move-object v2, p0

    .line 80
    move-object v5, v0

    .line 81
    move v6, v8

    .line 82
    goto :goto_3

    .line 83
    :cond_3
    :goto_1
    move v2, v8

    .line 84
    goto :goto_2

    .line 85
    :catchall_1
    move-exception v0

    .line 86
    move-object v5, v0

    .line 87
    move v6, v2

    .line 88
    move-object v2, p0

    .line 89
    goto :goto_3

    .line 90
    :catchall_2
    move-exception v0

    .line 91
    move v6, v2

    .line 92
    move-object v4, v5

    .line 93
    move-object v2, p0

    .line 94
    move-object v5, v0

    .line 95
    goto :goto_3

    .line 96
    :cond_4
    :try_start_4
    invoke-interface {v7, v8}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->incMessagesRead(I)V

    .line 99
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 101
    iput-boolean v2, v6, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->readPending:Z

    .line 103
    invoke-interface {v3, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 106
    :try_start_5
    invoke-interface {v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->continueReading()Z

    .line 109
    move-result v5

    .line 110
    if-nez v5, :cond_1

    .line 112
    :goto_2
    invoke-interface {v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->readComplete()V

    .line 115
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 118
    if-eqz v2, :cond_5

    .line 120
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->closeOnRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 123
    :cond_5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 125
    iget-boolean v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->readPending:Z

    .line 127
    if-nez v0, :cond_6

    .line 129
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 132
    move-result v0

    .line 133
    if-nez v0, :cond_6

    .line 135
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->removeReadOp()V

    .line 138
    return-void

    .line 139
    :cond_6
    move-object v2, p0

    .line 140
    goto :goto_4

    .line 141
    :goto_3
    :try_start_6
    invoke-direct/range {v2 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->handleReadException(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Throwable;ZLcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 144
    iget-object v0, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 146
    iget-boolean v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->readPending:Z

    .line 148
    if-nez v0, :cond_7

    .line 150
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 153
    move-result v0

    .line 154
    if-nez v0, :cond_7

    .line 156
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->removeReadOp()V

    .line 159
    :cond_7
    :goto_4
    return-void

    .line 160
    :catchall_3
    move-exception v0

    .line 161
    iget-object v3, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 163
    iget-boolean v3, v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->readPending:Z

    .line 165
    if-nez v3, :cond_8

    .line 167
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 170
    move-result v1

    .line 171
    if-nez v1, :cond_8

    .line 173
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->removeReadOp()V

    .line 176
    :cond_8
    throw v0
.end method
