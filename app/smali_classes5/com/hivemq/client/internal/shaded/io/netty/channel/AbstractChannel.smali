.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;
.source "AbstractChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AnnotatedSocketException;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AnnotatedNoRouteToHostException;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AnnotatedConnectException;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;,
        Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
    }
.end annotation


# static fields
.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final closeFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

.field private closeInitiated:Z

.field private volatile eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

.field private final id:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

.field private initialCloseCause:Ljava/lang/Throwable;

.field private volatile localAddress:Ljava/net/SocketAddress;

.field private final parent:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field private final pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

.field private volatile registered:Z

.field private volatile remoteAddress:Ljava/net/SocketAddress;

.field private strVal:Ljava/lang/String;

.field private strValActive:Z

.field private final unsafe:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

.field private final unsafeVoidPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;-><init>()V

    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Z)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafeVoidPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->closeFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->parent:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->newId()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->id:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->newChannelPipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    return-void
.end method

.method protected constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;)V
    .locals 2

    .prologue
    .line 8
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/DefaultAttributeMap;-><init>()V

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Z)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafeVoidPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 10
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->closeFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 11
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->parent:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 12
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->id:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 14
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->newChannelPipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->registered:Z

    .line 3
    return p0
.end method

.method static synthetic access$002(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->registered:Z

    .line 3
    return p1
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 3
    return-object p0
.end method

.method static synthetic access$102(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 3
    return-object p1
.end method

.method static synthetic access$1200(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Ljava/lang/Throwable;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->initialCloseCause:Ljava/lang/Throwable;

    .line 3
    return-object p0
.end method

.method static synthetic access$1202(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->initialCloseCause:Ljava/lang/Throwable;

    .line 3
    return-object p1
.end method

.method static synthetic access$1300(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafeVoidPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/VoidChannelPromise;

    .line 3
    return-object p0
.end method

.method static synthetic access$300()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    return-object v0
.end method

.method static synthetic access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->closeFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 3
    return-object p0
.end method

.method static synthetic access$500(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    return-object p0
.end method

.method static synthetic access$602(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->remoteAddress:Ljava/net/SocketAddress;

    .line 3
    return-object p1
.end method

.method static synthetic access$702(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->localAddress:Ljava/net/SocketAddress;

    .line 3
    return-object p1
.end method

.method static synthetic access$800(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->closeInitiated:Z

    .line 3
    return p0
.end method

.method static synthetic access$802(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;Z)Z
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->closeInitiated:Z

    .line 3
    return p1
.end method


# virtual methods
.method public alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getAllocator()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public bytesBeforeUnwritable()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->bytesBeforeUnwritable()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, 0x0

    .line 16
    return-wide v0
.end method

.method public bytesBeforeWritable()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->bytesBeforeWritable()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide v0, 0x7fffffffffffffffL

    .line 19
    return-wide v0
.end method

.method public close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public closeFuture()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->closeFuture:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$CloseFuture;

    .line 3
    return-object v0
.end method

.method public final compareTo(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)I
    .locals 1

    .prologue
    if-ne p0, p1, :cond_0

    const/4 p1, 0x0

    return p1

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->id()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    move-result-object v0

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->id()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->compareTo(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)I

    move-result p1

    return p1
.end method

.method public connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->connect(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public deregister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->deregister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public disconnect()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->disconnect()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0
.end method

.method public disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method protected abstract doBeginRead()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected abstract doBind(Ljava/net/SocketAddress;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected abstract doClose()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected doDeregister()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected abstract doDisconnect()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected doRegister()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected doShutdownOutput()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->doClose()V

    .line 4
    return-void
.end method

.method protected abstract doWrite(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    return p1
.end method

.method public eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 8
    const-string v1, "channel not registered to an event loop"

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method protected filterOutboundMessage(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    return-object p1
.end method

.method public flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    return-object p0
.end method

.method public bridge synthetic flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object v0

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->id:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final id()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->id:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    .line 3
    return-object v0
.end method

.method protected invalidateLocalAddress()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->localAddress:Ljava/net/SocketAddress;

    .line 4
    return-void
.end method

.method protected invalidateRemoteAddress()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->remoteAddress:Ljava/net/SocketAddress;

    .line 4
    return-void
.end method

.method protected abstract isCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)Z
.end method

.method public isRegistered()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->registered:Z

    .line 3
    return v0
.end method

.method public isWritable()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->outboundBuffer()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->isWritable()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public localAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->localAddress:Ljava/net/SocketAddress;

    .line 3
    if-nez v0, :cond_0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->localAddress()Ljava/net/SocketAddress;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->localAddress:Ljava/net/SocketAddress;
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    return-object v0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    const/4 v0, 0x0

    .line 19
    return-object v0

    .line 20
    :goto_0
    throw v0

    .line 21
    :cond_0
    return-object v0
.end method

.method protected abstract localAddress0()Ljava/net/SocketAddress;
.end method

.method protected final maxMessagesPerWrite()I
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;

    .line 11
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->getMaxMessagesPerWrite()I

    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->MAX_MESSAGES_PER_WRITE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 18
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Integer;

    .line 24
    if-nez v0, :cond_1

    .line 26
    const v0, 0x7fffffff

    .line 29
    return v0

    .line 30
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 33
    move-result v0

    .line 34
    return v0
.end method

.method protected newChannelPipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 6
    return-object v0
.end method

.method public newFailedFuture(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->newFailedFuture(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected newId()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelId;->newInstance()Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelId;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public newProgressivePromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->newProgressivePromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelProgressivePromise;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public newSucceededFuture()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->newSucceededFuture()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method protected abstract newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
.end method

.method public parent()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->parent:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    return-object v0
.end method

.method public pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    return-object v0
.end method

.method public read()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    return-object p0
.end method

.method public bridge synthetic read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object v0

    return-object v0
.end method

.method public remoteAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->remoteAddress:Ljava/net/SocketAddress;

    .line 3
    if-nez v0, :cond_0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->remoteAddress()Ljava/net/SocketAddress;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->remoteAddress:Ljava/net/SocketAddress;
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    return-object v0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    const/4 v0, 0x0

    .line 19
    return-object v0

    .line 20
    :goto_0
    throw v0

    .line 21
    :cond_0
    return-object v0
.end method

.method protected abstract remoteAddress0()Ljava/net/SocketAddress;
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->strValActive:Z

    .line 7
    if-ne v1, v0, :cond_0

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->strVal:Ljava/lang/String;

    .line 11
    if-eqz v1, :cond_0

    .line 13
    return-object v1

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->remoteAddress()Ljava/net/SocketAddress;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->localAddress()Ljava/net/SocketAddress;

    .line 21
    move-result-object v2

    .line 22
    const-string v3, ", L:"

    .line 24
    const/16 v4, 0x5d

    .line 26
    const-string v5, "[id: 0x"

    .line 28
    if-eqz v1, :cond_2

    .line 30
    const/16 v6, 0x60

    .line 32
    invoke-static {v6, v5}, Landroidx/fragment/app/a;->a(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    move-result-object v5

    .line 36
    iget-object v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->id:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    .line 38
    invoke-interface {v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;->asShortText()Ljava/lang/String;

    .line 41
    move-result-object v6

    .line 42
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    if-eqz v0, :cond_1

    .line 53
    const-string v2, " - "

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const-string v2, " ! "

    .line 58
    :goto_0
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    const-string v2, "R:"

    .line 63
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 72
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    move-result-object v1

    .line 76
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->strVal:Ljava/lang/String;

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    if-eqz v2, :cond_3

    .line 81
    const/16 v1, 0x40

    .line 83
    invoke-static {v1, v5}, Landroidx/fragment/app/a;->a(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    move-result-object v1

    .line 87
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->id:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    .line 89
    invoke-interface {v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;->asShortText()Ljava/lang/String;

    .line 92
    move-result-object v5

    .line 93
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    move-result-object v1

    .line 109
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->strVal:Ljava/lang/String;

    .line 111
    goto :goto_1

    .line 112
    :cond_3
    const/16 v1, 0x10

    .line 114
    invoke-static {v1, v5}, Landroidx/fragment/app/a;->a(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    move-result-object v1

    .line 118
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->id:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;

    .line 120
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelId;->asShortText()Ljava/lang/String;

    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 130
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    move-result-object v1

    .line 134
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->strVal:Ljava/lang/String;

    .line 136
    :goto_1
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->strValActive:Z

    .line 138
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->strVal:Ljava/lang/String;

    .line 140
    return-object v0
.end method

.method public unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 3
    return-object v0
.end method

.method protected validateFileRegion(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->validate(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;J)V

    .line 4
    return-void
.end method

.method public final voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->voidPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->write(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->pipeline:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;->writeAndFlush(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method
