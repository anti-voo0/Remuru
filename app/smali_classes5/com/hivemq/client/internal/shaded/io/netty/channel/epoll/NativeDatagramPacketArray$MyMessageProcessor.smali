.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;
.super Ljava/lang/Object;
.source "NativeDatagramPacketArray.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer$MessageProcessor;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "MyMessageProcessor"
.end annotation


# instance fields
.field private connected:Z

.field private maxMessagesPerWrite:I

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;)V

    return-void
.end method

.method static synthetic access$202(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;->connected:Z

    .line 3
    return p1
.end method

.method static synthetic access$302(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;I)I
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;->maxMessagesPerWrite:I

    .line 3
    return p1
.end method


# virtual methods
.method public processMessage(Ljava/lang/Object;)Z
    .locals 8

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DatagramPacket;

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->content()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    move-object v3, v0

    .line 13
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 15
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    move-object v0, p1

    .line 20
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;

    .line 22
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/SegmentedDatagramPacket;->segmentSize()I

    .line 25
    move-result v0

    .line 26
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 29
    move-result v2

    .line 30
    if-le v2, v0, :cond_0

    .line 32
    move v6, v0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v6, v1

    .line 35
    :goto_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 37
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 40
    move-result v4

    .line 41
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 44
    move-result v5

    .line 45
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultAddressedEnvelope;->recipient()Ljava/net/SocketAddress;

    .line 48
    move-result-object p1

    .line 49
    move-object v7, p1

    .line 50
    check-cast v7, Ljava/net/InetSocketAddress;

    .line 52
    invoke-static/range {v2 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;IIILjava/net/InetSocketAddress;)Z

    .line 55
    move-result p1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 59
    if-eqz v0, :cond_2

    .line 61
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;->connected:Z

    .line 63
    if-eqz v0, :cond_2

    .line 65
    move-object v3, p1

    .line 66
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 68
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;

    .line 70
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 73
    move-result v4

    .line 74
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 77
    move-result v5

    .line 78
    const/4 v6, 0x0

    .line 79
    const/4 v7, 0x0

    .line 80
    invoke-static/range {v2 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;IIILjava/net/InetSocketAddress;)Z

    .line 83
    move-result p1

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    move p1, v1

    .line 86
    :goto_1
    if-eqz p1, :cond_3

    .line 88
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;->maxMessagesPerWrite:I

    .line 90
    const/4 v0, 0x1

    .line 91
    sub-int/2addr p1, v0

    .line 92
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$MyMessageProcessor;->maxMessagesPerWrite:I

    .line 94
    if-lez p1, :cond_3

    .line 96
    return v0

    .line 97
    :cond_3
    return v1
.end method
