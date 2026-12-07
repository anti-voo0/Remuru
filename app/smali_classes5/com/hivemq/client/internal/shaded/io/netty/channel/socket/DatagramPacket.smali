.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;
.source "DatagramPacket.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope<",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
        "Ljava/net/InetSocketAddress;",
        ">;",
        "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/net/InetSocketAddress;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;-><init>(Ljava/lang/Object;Ljava/net/SocketAddress;)V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;-><init>(Ljava/lang/Object;Ljava/net/SocketAddress;Ljava/net/SocketAddress;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->content()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 7
    return-object v0
.end method

.method public bridge synthetic copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->copy()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public copy()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->content()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->copy()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public duplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->content()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->duplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 3

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->recipient()Ljava/net/SocketAddress;

    move-result-object v1

    check-cast v1, Ljava/net/InetSocketAddress;

    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->sender()Ljava/net/SocketAddress;

    move-result-object v2

    check-cast v2, Ljava/net/InetSocketAddress;

    invoke-direct {v0, p1, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V

    return-object v0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 0

    .prologue
    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;

    return-object p0
.end method

.method public retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 0

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;

    return-object p0
.end method

.method public bridge synthetic retain()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic retain(I)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->content()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->retainedDuplicate()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->replace(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufHolder;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .locals 1

    .prologue
    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object p1

    return-object p1
.end method

.method public touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 0

    .prologue
    .line 7
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;

    return-object p0
.end method

.method public touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;
    .locals 0

    .prologue
    .line 8
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;

    return-object p0
.end method

.method public bridge synthetic touch()Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 1

    .prologue
    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;
    .locals 0

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;->touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    move-result-object p1

    return-object p1
.end method
