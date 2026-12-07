.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DefaultSocketChannelConfig;
.source "NioSocketChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "NioSocketChannelConfig"
.end annotation


# instance fields
.field private volatile maxBytesPerGatheringWrite:I

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;Ljava/net/Socket;)V
    .locals 0

    .prologue
    .line 2
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;

    .line 3
    invoke-direct {p0, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DefaultSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannel;Ljava/net/Socket;)V

    const p1, 0x7fffffff

    .line 4
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->maxBytesPerGatheringWrite:I

    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->calculateMaxBytesPerGatheringWrite()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;Ljava/net/Socket;Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;Ljava/net/Socket;)V

    return-void
.end method

.method private calculateMaxBytesPerGatheringWrite()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DefaultSocketChannelConfig;->getSendBufferSize()I

    .line 4
    move-result v0

    .line 5
    shl-int/lit8 v0, v0, 0x1

    .line 7
    if-lez v0, :cond_0

    .line 9
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->setMaxBytesPerGatheringWrite(I)V

    .line 12
    :cond_0
    return-void
.end method

.method private jdkChannel()Ljava/nio/channels/SocketChannel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;->javaChannel()Ljava/nio/channels/SocketChannel;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method


# virtual methods
.method protected autoReadCleared()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;->access$600(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;)V

    .line 6
    return-void
.end method

.method getMaxBytesPerGatheringWrite()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->maxBytesPerGatheringWrite:I

    .line 3
    return v0
.end method

.method public getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioChannelOption;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->jdkChannel()Ljava/nio/channels/SocketChannel;

    .line 15
    move-result-object v0

    .line 16
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioChannelOption;

    .line 18
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioChannelOption;->getOption(Ljava/nio/channels/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioChannelOption;)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :cond_0
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DefaultSocketChannelConfig;->getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public getOptions()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DefaultSocketChannelConfig;->getOptions()Ljava/util/Map;

    .line 11
    move-result-object v0

    .line 12
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->jdkChannel()Ljava/nio/channels/SocketChannel;

    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioChannelOption;->getOptions(Ljava/nio/channels/Channel;)[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->getOptions(Ljava/util/Map;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/util/Map;

    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_0
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DefaultSocketChannelConfig;->getOptions()Ljava/util/Map;

    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method setMaxBytesPerGatheringWrite(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->maxBytesPerGatheringWrite:I

    .line 3
    return-void
.end method

.method public setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "TT;>;TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-lt v0, v1, :cond_0

    .line 8
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioChannelOption;

    .line 10
    if-eqz v0, :cond_0

    .line 12
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->jdkChannel()Ljava/nio/channels/SocketChannel;

    .line 15
    move-result-object v0

    .line 16
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioChannelOption;

    .line 18
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioChannelOption;->setOption(Ljava/nio/channels/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioChannelOption;Ljava/lang/Object;)Z

    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DefaultSocketChannelConfig;->setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z

    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public bridge synthetic setSendBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->setSendBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setSendBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DefaultSocketChannelConfig;->setSendBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelConfig;->calculateMaxBytesPerGatheringWrite()V

    return-object p0
.end method
