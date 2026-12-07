.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
.source "SegmentedDatagramPacket.java"


# instance fields
.field private final segmentSize:I


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILjava/net/InetSocketAddress;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/net/InetSocketAddress;)V

    .line 2
    const-string p1, "segmentSize"

    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositive(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->segmentSize:I

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILjava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V

    .line 4
    const-string p1, "segmentSize"

    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositive(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->segmentSize:I

    return-void
.end method


# virtual methods
.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->copy()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->copy()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;
    .locals 5

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->content()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v1

    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->segmentSize:I

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->recipient()Ljava/net/SocketAddress;

    move-result-object v3

    check-cast v3, Ljava/net/InetSocketAddress;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->sender()Ljava/net/SocketAddress;

    move-result-object v4

    check-cast v4, Ljava/net/InetSocketAddress;

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILjava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;
    .locals 5

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->content()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v1

    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->segmentSize:I

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->recipient()Ljava/net/SocketAddress;

    move-result-object v3

    check-cast v3, Ljava/net/InetSocketAddress;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->sender()Ljava/net/SocketAddress;

    move-result-object v4

    check-cast v4, Ljava/net/InetSocketAddress;

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILjava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V

    return-object v0
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;
    .locals 4

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->segmentSize:I

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->recipient()Ljava/net/SocketAddress;

    move-result-object v2

    check-cast v2, Ljava/net/InetSocketAddress;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->sender()Ljava/net/SocketAddress;

    move-result-object v3

    check-cast v3, Ljava/net/InetSocketAddress;

    invoke-direct {v0, p1, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILjava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V

    return-object v0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;
    .locals 0

    .prologue
    .line 9
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;
    .locals 0

    .prologue
    .line 10
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 8
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;
    .locals 5

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->content()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v1

    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->segmentSize:I

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->recipient()Ljava/net/SocketAddress;

    move-result-object v3

    check-cast v3, Ljava/net/InetSocketAddress;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->sender()Ljava/net/SocketAddress;

    move-result-object v4

    check-cast v4, Ljava/net/InetSocketAddress;

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;ILjava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V

    return-object v0
.end method

.method public segmentSize()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->segmentSize:I

    .line 3
    return v0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;
    .locals 0

    .prologue
    .line 9
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;
    .locals 0

    .prologue
    .line 10
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 8
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    move-result-object p1

    return-object p1
.end method
