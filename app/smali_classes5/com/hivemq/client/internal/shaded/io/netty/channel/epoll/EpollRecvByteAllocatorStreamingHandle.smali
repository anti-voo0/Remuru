.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorStreamingHandle;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;
.source "EpollRecvByteAllocatorStreamingHandle.java"


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;)V

    .line 4
    return-void
.end method


# virtual methods
.method maybeMoreDataToRead()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->attemptedBytesRead()I

    .line 8
    move-result v1

    .line 9
    if-eq v0, v1, :cond_1

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->isReceivedRdHup()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    return v0
.end method
