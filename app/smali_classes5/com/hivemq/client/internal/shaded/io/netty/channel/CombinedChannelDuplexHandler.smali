.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;
.source "CombinedChannelDuplexHandler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<I::",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;",
        "O::",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z

.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private volatile handlerAdded:Z

.field private inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

.field private inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TI;"
        }
    .end annotation
.end field

.field private outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

.field private outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TO;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method protected constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;-><init>()V

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;->ensureNotSharable()V

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;TO;)V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;-><init>()V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerAdapter;->ensureNotSharable()V

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->init(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;)V

    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    return-object p0
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 3
    return-object p0
.end method

.method static synthetic access$200()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    return-object v0
.end method

.method private checkAdded()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->handlerAdded:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "handler not added to pipeline yet"

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method private validate(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;TO;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 3
    if-nez v0, :cond_2

    .line 5
    const-string v0, "inboundHandler"

    .line 7
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    const-string v0, "outboundHandler"

    .line 12
    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 17
    if-nez p1, :cond_1

    .line 19
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 21
    if-nez p1, :cond_0

    .line 23
    return-void

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    const-string p2, "outboundHandler must not implement ChannelInboundHandler to get combined."

    .line 28
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    throw p1

    .line 32
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 34
    const-string p2, "inboundHandler must not implement ChannelOutboundHandler to get combined."

    .line 36
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    throw p1

    .line 40
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    const-string p2, "init() can not be invoked if CombinedChannelDuplexHandler was constructed with non-default constructor."

    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p1
.end method


# virtual methods
.method public bind(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 9
    invoke-interface {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->bind(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 16
    return-void
.end method

.method public channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 9
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelActive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 9
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 9
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 9
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelReadComplete()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public channelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 9
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public channelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 9
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelUnregistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public channelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 9
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->channelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireChannelWritabilityChanged()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 9
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 16
    return-void
.end method

.method public connect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 9
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->connect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 16
    return-void
.end method

.method public deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 9
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 16
    return-void
.end method

.method public disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 9
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 16
    return-void
.end method

.method public exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 9
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 9
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 9
    invoke-direct {v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V

    .line 12
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 14
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$1;

    .line 16
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 18
    invoke-direct {v0, p0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)V

    .line 21
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->handlerAdded:Z

    .line 26
    :try_start_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 28
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 30
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;->handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 35
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 37
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;->handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 44
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 46
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;->handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 49
    throw p1

    .line 50
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    const-string v0, "init() must be invoked before being added to a ChannelPipeline if CombinedChannelDuplexHandler was constructed with the default constructor."

    .line 54
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1
.end method

.method public handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->remove()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->remove()V

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 15
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->remove()V

    .line 18
    throw p1
.end method

.method protected final inboundHandler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TI;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 3
    return-object v0
.end method

.method protected final init(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TI;TO;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->validate(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;)V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 8
    return-void
.end method

.method protected final outboundHandler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TO;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 3
    return-object v0
.end method

.method public read(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 9
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->read(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public final removeInboundHandler()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->checkAdded()V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 6
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->remove()V

    .line 9
    return-void
.end method

.method public final removeOutboundHandler()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->checkAdded()V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 6
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->remove()V

    .line 9
    return-void
.end method

.method public userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->inboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;

    .line 9
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;->userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 16
    return-void
.end method

.method public write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundCtx:Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;

    .line 3
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->removed:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->outboundHandler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;

    .line 9
    invoke-interface {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;->write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler$DelegatingChannelHandlerContext;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 16
    return-void
.end method
