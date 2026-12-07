.class Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;
.super Ljava/lang/Object;
.source "AbstractChannelHandlerContext.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

.field final synthetic val$localAddress:Ljava/net/SocketAddress;

.field final synthetic val$next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field final synthetic val$remoteAddress:Ljava/net/SocketAddress;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;->val$next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;->val$remoteAddress:Ljava/net/SocketAddress;

    .line 7
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;->val$localAddress:Ljava/net/SocketAddress;

    .line 9
    iput-object p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;->val$next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;->val$remoteAddress:Ljava/net/SocketAddress;

    .line 5
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;->val$localAddress:Ljava/net/SocketAddress;

    .line 7
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$9;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->access$1000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 12
    return-void
.end method
