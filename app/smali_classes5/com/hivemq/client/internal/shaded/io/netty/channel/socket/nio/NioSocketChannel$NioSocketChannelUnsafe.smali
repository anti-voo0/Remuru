.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelUnsafe;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;
.source "NioSocketChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "NioSocketChannelUnsafe"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelUnsafe;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;)V

    return-void
.end method


# virtual methods
.method protected prepareToClose()Ljava/util/concurrent/Executor;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;->javaChannel()Ljava/nio/channels/SocketChannel;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->isOpen()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;

    .line 15
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;->getSoLinger()I

    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_0

    .line 25
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel$NioSocketChannelUnsafe;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;

    .line 27
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;->access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;)V

    .line 30
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    return-object v0

    .line 33
    :catchall_0
    :cond_0
    const/4 v0, 0x0

    .line 34
    return-object v0
.end method
