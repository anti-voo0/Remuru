.class Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;
.source "EpollRecvByteAllocatorHandle.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;


# instance fields
.field private final defaultMaybeMoreDataSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;

.field private isEdgeTriggered:Z

.field private final preferredDirectByteBufAllocator:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;

.field private receivedRdHup:Z


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;)V

    .line 4
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;

    .line 6
    invoke-direct {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->preferredDirectByteBufAllocator:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;

    .line 11
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle$1;

    .line 13
    invoke-direct {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;)V

    .line 16
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->defaultMaybeMoreDataSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;

    .line 18
    return-void
.end method


# virtual methods
.method public final allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->preferredDirectByteBufAllocator:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;->updateAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)V

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->delegate()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->preferredDirectByteBufAllocator:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PreferredDirectByteBufAllocator;

    .line 12
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->allocate(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final continueReading()Z
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->defaultMaybeMoreDataSupplier:Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->continueReading(Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;)Z

    move-result v0

    return v0
.end method

.method public final continueReading(Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->delegate()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$ExtendedHandle;->continueReading(Lcom/hivemq/client/internal/shaded/io/netty/util/UncheckedBooleanSupplier;)Z

    move-result p1

    return p1
.end method

.method final edgeTriggered(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->isEdgeTriggered:Z

    .line 3
    return-void
.end method

.method final isEdgeTriggered()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->isEdgeTriggered:Z

    .line 3
    return v0
.end method

.method final isReceivedRdHup()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->receivedRdHup:Z

    .line 3
    return v0
.end method

.method maybeMoreDataToRead()Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->isEdgeTriggered:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead()I

    .line 8
    move-result v0

    .line 9
    if-gtz v0, :cond_1

    .line 11
    :cond_0
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->isEdgeTriggered:Z

    .line 13
    if-nez v0, :cond_2

    .line 15
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->lastBytesRead()I

    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$DelegatingHandle;->attemptedBytesRead()I

    .line 22
    move-result v1

    .line 23
    if-ne v0, v1, :cond_2

    .line 25
    :cond_1
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_2
    const/4 v0, 0x0

    .line 28
    return v0
.end method

.method final receivedRdHup()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollRecvByteAllocatorHandle;->receivedRdHup:Z

    .line 4
    return-void
.end method
