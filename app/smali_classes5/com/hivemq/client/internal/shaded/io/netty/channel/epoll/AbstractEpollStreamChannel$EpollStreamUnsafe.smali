.class Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;
.source "AbstractEpollStreamChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "EpollStreamUnsafe"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    .line 6
    return-void
.end method

.method private handleReadException(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Throwable;ZLcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_1

    .line 4
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->readPending:Z

    .line 12
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 19
    :cond_1
    :goto_0
    invoke-virtual {p5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->readComplete()V

    .line 22
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 25
    invoke-interface {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 28
    if-nez p4, :cond_3

    .line 30
    instance-of p1, p3, Ljava/lang/OutOfMemoryError;

    .line 32
    if-nez p1, :cond_3

    .line 34
    instance-of p1, p3, Ljava/io/IOException;

    .line 36
    if-eqz p1, :cond_2

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    return-void

    .line 40
    :cond_3
    :goto_1
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->shutdownInput(Z)V

    .line 43
    return-void
.end method


# virtual methods
.method epollInReady()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    .line 6
    move-result-object v1

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 9
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->shouldBreakEpollInReady(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->clearEpollIn0()V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;

    .line 22
    move-result-object v7

    .line 23
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 25
    sget v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    .line 27
    invoke-virtual {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isFlagSet(I)Z

    .line 30
    move-result v0

    .line 31
    invoke-virtual {v7, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->edgeTriggered(Z)V

    .line 34
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 36
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getAllocator()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v7, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->reset(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 47
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInBefore()V

    .line 50
    const/4 v2, 0x0

    .line 51
    move-object v4, v2

    .line 52
    :cond_1
    const/4 v5, 0x1

    .line 53
    const/4 v6, 0x0

    .line 54
    if-nez v4, :cond_2

    .line 56
    :try_start_0
    iget-object v8, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 58
    invoke-static {v8}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;)Ljava/util/Queue;

    .line 61
    move-result-object v4

    .line 62
    if-eqz v4, :cond_5

    .line 64
    goto :goto_1

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    move-object v5, v0

    .line 67
    move-object v8, v4

    .line 68
    :goto_0
    move-object v4, v2

    .line 69
    move-object v2, p0

    .line 70
    goto/16 :goto_6

    .line 72
    :cond_2
    :goto_1
    invoke-interface {v4}, Ljava/util/Queue;->peek()Ljava/lang/Object;

    .line 75
    move-result-object v8

    .line 76
    check-cast v8, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;

    .line 78
    if-eqz v8, :cond_5

    .line 80
    invoke-virtual {v8, v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$SpliceInTask;->spliceIn(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;)Z

    .line 83
    move-result v8

    .line 84
    invoke-virtual {v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->isReceivedRdHup()Z

    .line 87
    move-result v9

    .line 88
    if-eqz v9, :cond_3

    .line 90
    invoke-virtual {p0, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->shutdownInput(Z)V

    .line 93
    :cond_3
    if-eqz v8, :cond_4

    .line 95
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 97
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;->isActive()Z

    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_8

    .line 103
    invoke-interface {v4}, Ljava/util/Queue;->remove()Ljava/lang/Object;

    .line 106
    goto :goto_4

    .line 107
    :cond_4
    :goto_2
    move v5, v6

    .line 108
    goto :goto_5

    .line 109
    :cond_5
    invoke-virtual {v7, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 112
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 113
    :try_start_1
    iget-object v9, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 115
    invoke-virtual {v9, v8}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doReadBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I

    .line 118
    move-result v9

    .line 119
    invoke-virtual {v7, v9}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead(I)V

    .line 122
    invoke-virtual {v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead()I

    .line 125
    move-result v9

    .line 126
    if-gtz v9, :cond_7

    .line 128
    invoke-interface {v8}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 131
    :try_start_2
    invoke-virtual {v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead()I

    .line 134
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 135
    if-gez v0, :cond_6

    .line 137
    goto :goto_3

    .line 138
    :cond_6
    move v5, v6

    .line 139
    :goto_3
    if-eqz v5, :cond_9

    .line 141
    :try_start_3
    iput-boolean v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->readPending:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 143
    goto :goto_5

    .line 144
    :catchall_1
    move-exception v0

    .line 145
    move-object v8, v4

    .line 146
    move v6, v5

    .line 147
    move-object v5, v0

    .line 148
    goto :goto_0

    .line 149
    :catchall_2
    move-exception v0

    .line 150
    move-object v2, v8

    .line 151
    move-object v8, v4

    .line 152
    move-object v4, v2

    .line 153
    move-object v2, p0

    .line 154
    move-object v5, v0

    .line 155
    goto :goto_6

    .line 156
    :cond_7
    :try_start_4
    invoke-virtual {v7, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->incMessagesRead(I)V

    .line 159
    iput-boolean v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->readPending:Z

    .line 161
    invoke-interface {v3, v8}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 164
    :try_start_5
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 166
    invoke-virtual {v5, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->shouldBreakEpollInReady(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z

    .line 169
    move-result v5

    .line 170
    if-eqz v5, :cond_8

    .line 172
    goto :goto_2

    .line 173
    :cond_8
    :goto_4
    invoke-virtual {v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->continueReading()Z

    .line 176
    move-result v5
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 177
    if-nez v5, :cond_1

    .line 179
    goto :goto_2

    .line 180
    :cond_9
    :goto_5
    :try_start_6
    invoke-virtual {v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->readComplete()V

    .line 183
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 186
    if-eqz v5, :cond_a

    .line 188
    invoke-virtual {p0, v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->shutdownInput(Z)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 191
    :cond_a
    if-nez v4, :cond_b

    .line 193
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 196
    return-void

    .line 197
    :cond_b
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 200
    move-result v0

    .line 201
    if-nez v0, :cond_c

    .line 203
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 205
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->clearEpollIn()V

    .line 208
    return-void

    .line 209
    :cond_c
    move-object v2, p0

    .line 210
    goto :goto_7

    .line 211
    :goto_6
    :try_start_7
    invoke-direct/range {v2 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->handleReadException(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Throwable;ZLcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 214
    if-nez v8, :cond_d

    .line 216
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 219
    goto :goto_7

    .line 220
    :cond_d
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 223
    move-result v0

    .line 224
    if-nez v0, :cond_e

    .line 226
    iget-object v0, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 228
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->clearEpollIn()V

    .line 231
    :cond_e
    :goto_7
    return-void

    .line 232
    :catchall_3
    move-exception v0

    .line 233
    if-eqz v8, :cond_f

    .line 235
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->isAutoRead()Z

    .line 238
    move-result v1

    .line 239
    if-nez v1, :cond_10

    .line 241
    iget-object v1, v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel$EpollStreamUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollStreamChannel;

    .line 243
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->clearEpollIn()V

    .line 246
    goto :goto_8

    .line 247
    :cond_f
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->epollInFinally(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 250
    :cond_10
    :goto_8
    throw v0
.end method

.method newEpollHandle(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorStreamingHandle;

    .line 3
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorStreamingHandle;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;)V

    .line 6
    return-object v0
.end method

.method protected prepareToClose()Ljava/util/concurrent/Executor;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->prepareToClose()Ljava/util/concurrent/Executor;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
