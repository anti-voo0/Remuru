.class Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$EpollHolder;
.super Ljava/lang/Object;
.source "NettyEventLoopProvider.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "EpollHolder"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic access$000()Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$EpollHolder;->eventLoopProvider()Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static eventLoopProvider()Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Epoll;->isAvailable()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 9
    new-instance v1, Lcom/hivemq/client/internal/netty/c;

    .line 11
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance v2, Lcom/hivemq/client/internal/netty/d;

    .line 16
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v0, v1, v2, v3}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;-><init>(Ljava/util/function/BiFunction;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;Lcom/hivemq/client/internal/netty/NettyEventLoopProvider$1;)V

    .line 23
    return-object v0

    .line 24
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;->access$200()Lcom/hivemq/client/internal/netty/NettyEventLoopProvider;

    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method
