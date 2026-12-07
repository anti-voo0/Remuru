.class Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator$1;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;
.source "ServerChannelRecvByteBufAllocator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator;->newHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/ServerChannelRecvByteBufAllocator;

    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMaxMessagesRecvByteBufAllocator;)V

    .line 6
    return-void
.end method


# virtual methods
.method public guess()I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x80

    .line 3
    return v0
.end method
