.class Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;
.super Ljava/lang/Object;
.source "CombinedChannelDuplexHandler.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "DelegatingChannelHandlerContext"
.end annotation


# instance fields
.field private final ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

.field private final handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

.field removed:Z


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 8
    return-void
.end method

.method static synthetic access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    return-object p0
.end method

.method static synthetic access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->remove0()V

    .line 4
    return-void
.end method

.method private remove0()V
    .locals 4

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;->handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;

    .line 17
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 19
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 26
    move-result-object v2

    .line 27
    const-string v3, ".handlerRemoved() has thrown an exception."

    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    move-result-object v2

    .line 33
    invoke-direct {v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipelineException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 36
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 39
    :cond_0
    return-void
.end method


# virtual methods
.method public alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public attr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeMap;->attr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->connect(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public deregister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->deregister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public disconnect()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->disconnect()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    return-object p1
.end method

.method public fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    return-object p1
.end method

.method public fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundInvoker;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object p1

    return-object p1
.end method

.method public flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method public handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public hasAttr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeMap;->hasAttr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public isRemoved()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->name()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public newFailedFuture(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newFailedFuture(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public newProgressivePromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newProgressivePromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public newSucceededFuture()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newSucceededFuture()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-object p0
.end method

.method public bridge synthetic read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    move-result-object v0

    return-object v0
.end method

.method final remove()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->remove0()V

    .line 14
    return-void

    .line 15
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext$1;

    .line 17
    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;)V

    .line 20
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 23
    return-void
.end method

.method public voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method
