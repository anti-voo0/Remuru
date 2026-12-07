.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;
.source "ServerChannelRecvByteBufAllocator.java"


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;-><init>(IZ)V

    .line 5
    return-void
.end method


# virtual methods
.method public newHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator$1;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator;)V

    .line 6
    return-object v0
.end method
