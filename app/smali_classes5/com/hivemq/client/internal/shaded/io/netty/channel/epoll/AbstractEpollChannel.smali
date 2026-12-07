.class abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;
.source "AbstractEpollChannel.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannel;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z

.field private static final METADATA:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;


# instance fields
.field protected volatile active:Z

.field private connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field private connectTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future<",
            "*>;"
        }
    .end annotation
.end field

.field epollInReadyRunnablePending:Z

.field protected flags:I

.field inputClosedSeenErrorOnRead:Z

.field private volatile local:Ljava/net/SocketAddress;

.field private volatile remote:Ljava/net/SocketAddress;

.field private requestedRemoteAddress:Ljava/net/SocketAddress;

.field protected final socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;-><init>(Z)V

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->METADATA:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    .line 9
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Ljava/net/SocketAddress;)V
    .locals 0

    .prologue
    .line 8
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 9
    sget p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 10
    const-string p1, "fd"

    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->active:Z

    .line 12
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->remote:Ljava/net/SocketAddress;

    .line 13
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->localAddress()Ljava/net/InetSocketAddress;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->local:Ljava/net/SocketAddress;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 3
    sget p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLET:I

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 4
    const-string p1, "fd"

    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 5
    iput-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->active:Z

    if-eqz p3, :cond_0

    .line 6
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->localAddress()Ljava/net/InetSocketAddress;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->local:Ljava/net/SocketAddress;

    .line 7
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->remoteAddress()Ljava/net/InetSocketAddress;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->remote:Ljava/net/SocketAddress;

    :cond_0
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;Z)V

    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isAllowHalfClosure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 3
    return-object p0
.end method

.method static synthetic access$102(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 3
    return-object p1
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Ljava/net/SocketAddress;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->requestedRemoteAddress:Ljava/net/SocketAddress;

    .line 3
    return-object p0
.end method

.method static synthetic access$202(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->requestedRemoteAddress:Ljava/net/SocketAddress;

    .line 3
    return-object p1
.end method

.method static synthetic access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->connectTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 3
    return-object p0
.end method

.method static synthetic access$302(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->connectTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 3
    return-object p1
.end method

.method static synthetic access$402(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Ljava/net/SocketAddress;)Ljava/net/SocketAddress;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->remote:Ljava/net/SocketAddress;

    .line 3
    return-object p1
.end method

.method protected static checkResolvable(Ljava/net/InetSocketAddress;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/net/InetSocketAddress;->isUnresolved()Z

    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p0, Ljava/nio/channels/UnresolvedAddressException;

    .line 10
    invoke-direct {p0}, Ljava/nio/channels/UnresolvedAddressException;-><init>()V

    .line 13
    throw p0
.end method

.method private static isAllowHalfClosure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannelConfig;->isAllowHalfClosure()Z

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    instance-of v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;

    .line 18
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;->isAllowHalfClosure()Z

    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method static isSoErrorZero(Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;)Z
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->getSoError()I

    .line 4
    move-result p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    if-nez p0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :catch_0
    move-exception p0

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method private modifyEvents()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isOpen()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->isRegistered()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 19
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->modify(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    .line 22
    :cond_0
    return-void
.end method

.method private static newDirectBuffer0(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 1

    .prologue
    .line 1
    invoke-interface {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->directBuffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p2, p1, v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    .line 15
    return-object p2
.end method


# virtual methods
.method final clearEpollIn()V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->isRegistered()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    .line 17
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->clearEpollIn0()V

    .line 26
    return-void

    .line 27
    :cond_0
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$2;

    .line 29
    invoke-direct {v2, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;)V

    .line 32
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 35
    return-void

    .line 36
    :cond_1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 38
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLIN:I

    .line 40
    not-int v1, v1

    .line 41
    and-int/2addr v0, v1

    .line 42
    iput v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 44
    return-void
.end method

.method clearFlag(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isFlagSet(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 9
    not-int p1, p1

    .line 10
    and-int/2addr p1, v0

    .line 11
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 13
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->modifyEvents()V

    .line 16
    :cond_0
    return-void
.end method

.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    move-result-object v0

    return-object v0
.end method

.method public abstract config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
.end method

.method protected final doBeginRead()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    .line 7
    const/4 v1, 0x1

    .line 8
    iput-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->readPending:Z

    .line 10
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLIN:I

    .line 12
    invoke-virtual {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->setFlag(I)V

    .line 15
    iget-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->maybeMoreDataToRead:Z

    .line 17
    if-eqz v1, :cond_0

    .line 19
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;->executeEpollInReadyRunnable(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)V

    .line 26
    :cond_0
    return-void
.end method

.method protected doBind(Ljava/net/SocketAddress;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Ljava/net/InetSocketAddress;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ljava/net/InetSocketAddress;

    .line 8
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->checkResolvable(Ljava/net/InetSocketAddress;)V

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 13
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->bind(Ljava/net/SocketAddress;)V

    .line 16
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 18
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->localAddress()Ljava/net/InetSocketAddress;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->local:Ljava/net/SocketAddress;

    .line 24
    return-void
.end method

.method protected doClose()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->active:Z

    .line 4
    const/4 v1, 0x1

    .line 5
    iput-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->inputClosedSeenErrorOnRead:Z

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 12
    new-instance v3, Ljava/nio/channels/ClosedChannelException;

    .line 14
    invoke-direct {v3}, Ljava/nio/channels/ClosedChannelException;-><init>()V

    .line 17
    invoke-interface {v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 20
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->connectPromise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_2

    .line 25
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->connectTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 27
    if-eqz v1, :cond_1

    .line 29
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cancel(Z)Z

    .line 32
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->connectTimeoutFuture:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 34
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->isRegistered()Z

    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 40
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;->inEventLoop()Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 50
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doDeregister()V

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$1;

    .line 56
    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    .line 59
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 64
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->close()V

    .line 67
    return-void

    .line 68
    :goto_2
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 70
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->close()V

    .line 73
    throw v0
.end method

.method protected doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Ljava/net/InetSocketAddress;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Ljava/net/InetSocketAddress;

    .line 8
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->checkResolvable(Ljava/net/InetSocketAddress;)V

    .line 11
    :cond_0
    instance-of v0, p1, Ljava/net/InetSocketAddress;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    move-object v0, p1

    .line 16
    check-cast v0, Ljava/net/InetSocketAddress;

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    :goto_0
    if-eqz v0, :cond_2

    .line 22
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->checkResolvable(Ljava/net/InetSocketAddress;)V

    .line 25
    :cond_2
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->remote:Ljava/net/SocketAddress;

    .line 27
    if-nez v1, :cond_6

    .line 29
    if-eqz p2, :cond_3

    .line 31
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 33
    invoke-virtual {v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->bind(Ljava/net/SocketAddress;)V

    .line 36
    :cond_3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doConnect0(Ljava/net/SocketAddress;)Z

    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_5

    .line 42
    if-nez v0, :cond_4

    .line 44
    goto :goto_1

    .line 45
    :cond_4
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 47
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->remoteAddress()Ljava/net/InetSocketAddress;

    .line 50
    move-result-object p1

    .line 51
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelUtil;->computeRemoteAddr(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)Ljava/net/InetSocketAddress;

    .line 54
    move-result-object p1

    .line 55
    :goto_1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->remote:Ljava/net/SocketAddress;

    .line 57
    :cond_5
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 59
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->localAddress()Ljava/net/InetSocketAddress;

    .line 62
    move-result-object p1

    .line 63
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->local:Ljava/net/SocketAddress;

    .line 65
    return p2

    .line 66
    :cond_6
    new-instance p1, Ljava/nio/channels/AlreadyConnectedException;

    .line 68
    invoke-direct {p1}, Ljava/nio/channels/AlreadyConnectedException;-><init>()V

    .line 71
    throw p1
.end method

.method doConnect0(Ljava/net/SocketAddress;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->connect(Ljava/net/SocketAddress;)Z

    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->EPOLLOUT:I

    .line 11
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->setFlag(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    return p1

    .line 18
    :goto_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doClose()V

    .line 21
    throw p1
.end method

.method protected doDeregister()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 7
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    .line 10
    return-void
.end method

.method protected doDisconnect()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->doClose()V

    .line 4
    return-void
.end method

.method protected final doReadBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->recvBufAllocHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writableBytes()I

    .line 16
    move-result v2

    .line 17
    invoke-interface {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator$Handle;->attemptedBytesRead(I)V

    .line 20
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hasMemoryAddress()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 28
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->memoryAddress()J

    .line 31
    move-result-wide v2

    .line 32
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->capacity()I

    .line 35
    move-result v4

    .line 36
    invoke-virtual {v1, v2, v3, v0, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->recvAddress(JII)I

    .line 39
    move-result v1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writableBytes()I

    .line 44
    move-result v1

    .line 45
    invoke-virtual {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 48
    move-result-object v1

    .line 49
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 51
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 54
    move-result v3

    .line 55
    invoke-virtual {v1}, Ljava/nio/Buffer;->limit()I

    .line 58
    move-result v4

    .line 59
    invoke-virtual {v2, v1, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->recv(Ljava/nio/ByteBuffer;II)I

    .line 62
    move-result v1

    .line 63
    :goto_0
    if-lez v1, :cond_1

    .line 65
    add-int/2addr v0, v1

    .line 66
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 69
    :cond_1
    return v1
.end method

.method protected doRegister()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->epollInReadyRunnablePending:Z

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 10
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->add(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;)V

    .line 13
    return-void
.end method

.method protected final doWriteBytes(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hasMemoryAddress()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 10
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->memoryAddress()J

    .line 13
    move-result-wide v2

    .line 14
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 17
    move-result v4

    .line 18
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 21
    move-result p2

    .line 22
    invoke-virtual {v0, v2, v3, v4, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->sendAddress(JII)I

    .line 25
    move-result p2

    .line 26
    if-lez p2, :cond_2

    .line 28
    int-to-long v2, p2

    .line 29
    invoke-virtual {p1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->removeBytes(J)V

    .line 32
    return v1

    .line 33
    :cond_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    .line 36
    move-result v0

    .line 37
    if-ne v0, v1, :cond_1

    .line 39
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 42
    move-result v0

    .line 43
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 46
    move-result v2

    .line 47
    invoke-virtual {p2, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 50
    move-result-object p2

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBuffer()Ljava/nio/ByteBuffer;

    .line 55
    move-result-object p2

    .line 56
    :goto_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 58
    invoke-virtual {p2}, Ljava/nio/Buffer;->position()I

    .line 61
    move-result v2

    .line 62
    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    .line 65
    move-result v3

    .line 66
    invoke-virtual {v0, p2, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->send(Ljava/nio/ByteBuffer;II)I

    .line 69
    move-result v0

    .line 70
    if-lez v0, :cond_2

    .line 72
    invoke-virtual {p2}, Ljava/nio/Buffer;->position()I

    .line 75
    move-result v2

    .line 76
    add-int/2addr v2, v0

    .line 77
    invoke-virtual {p2, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 80
    int-to-long v2, v0

    .line 81
    invoke-virtual {p1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;->removeBytes(J)V

    .line 84
    return v1

    .line 85
    :cond_2
    const p1, 0x7fffffff

    .line 88
    return p1
.end method

.method final doWriteOrSendBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/net/InetSocketAddress;Z)J
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->hasMemoryAddress()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->memoryAddress()J

    .line 10
    move-result-wide v2

    .line 11
    if-nez p2, :cond_0

    .line 13
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 15
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 18
    move-result p3

    .line 19
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 22
    move-result p1

    .line 23
    invoke-virtual {p2, v2, v3, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->sendAddress(JII)I

    .line 26
    move-result p1

    .line 27
    int-to-long p1, p1

    .line 28
    return-wide p1

    .line 29
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 31
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 34
    move-result v4

    .line 35
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 38
    move-result v5

    .line 39
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 42
    move-result-object v6

    .line 43
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 46
    move-result v7

    .line 47
    move v8, p3

    .line 48
    invoke-virtual/range {v1 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->sendToAddress(JIILjava/net/InetAddress;IZ)I

    .line 51
    move-result p1

    .line 52
    int-to-long p1, p1

    .line 53
    return-wide p1

    .line 54
    :cond_1
    move v6, p3

    .line 55
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->nioBufferCount()I

    .line 58
    move-result p3

    .line 59
    const/4 v0, 0x1

    .line 60
    if-le p3, v0, :cond_3

    .line 62
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 65
    move-result-object p3

    .line 66
    check-cast p3, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 68
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;->cleanIovArray()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;

    .line 71
    move-result-object p3

    .line 72
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 75
    move-result v0

    .line 76
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 79
    move-result v1

    .line 80
    invoke-virtual {p3, p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;->add(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Z

    .line 83
    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;->count()I

    .line 86
    move-result v3

    .line 87
    const/4 p1, 0x0

    .line 88
    if-nez p2, :cond_2

    .line 90
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 92
    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;->memoryAddress(I)J

    .line 95
    move-result-wide v0

    .line 96
    invoke-virtual {p2, v0, v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->writevAddresses(JI)J

    .line 99
    move-result-wide p1

    .line 100
    return-wide p1

    .line 101
    :cond_2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 103
    invoke-virtual {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/IovArray;->memoryAddress(I)J

    .line 106
    move-result-wide v1

    .line 107
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 110
    move-result-object v4

    .line 111
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 114
    move-result v5

    .line 115
    invoke-virtual/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->sendToAddresses(JILjava/net/InetAddress;IZ)I

    .line 118
    move-result p1

    .line 119
    int-to-long p1, p1

    .line 120
    return-wide p1

    .line 121
    :cond_3
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 124
    move-result p3

    .line 125
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 128
    move-result v0

    .line 129
    invoke-virtual {p1, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->internalNioBuffer(II)Ljava/nio/ByteBuffer;

    .line 132
    move-result-object v1

    .line 133
    if-nez p2, :cond_4

    .line 135
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 137
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 140
    move-result p2

    .line 141
    invoke-virtual {v1}, Ljava/nio/Buffer;->limit()I

    .line 144
    move-result p3

    .line 145
    invoke-virtual {p1, v1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->send(Ljava/nio/ByteBuffer;II)I

    .line 148
    move-result p1

    .line 149
    int-to-long p1, p1

    .line 150
    return-wide p1

    .line 151
    :cond_4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 153
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 156
    move-result v2

    .line 157
    invoke-virtual {v1}, Ljava/nio/Buffer;->limit()I

    .line 160
    move-result v3

    .line 161
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 164
    move-result-object v4

    .line 165
    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 168
    move-result v5

    .line 169
    invoke-virtual/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->sendTo(Ljava/nio/ByteBuffer;IILjava/net/InetAddress;IZ)I

    .line 172
    move-result p1

    .line 173
    int-to-long p1, p1

    .line 174
    return-wide p1
.end method

.method public final fd()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    return-object v0
.end method

.method public isActive()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->active:Z

    .line 3
    return v0
.end method

.method protected isCompatible(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)Z
    .locals 0

    .prologue
    .line 1
    instance-of p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollEventLoop;

    .line 3
    return p1
.end method

.method isFlagSet(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return p1
.end method

.method public isOpen()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->isOpen()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected localAddress0()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->local:Ljava/net/SocketAddress;

    .line 3
    return-object v0
.end method

.method public metadata()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->METADATA:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelMetadata;

    .line 3
    return-object v0
.end method

.method protected final newDirectBuffer(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->newDirectBuffer(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1
.end method

.method protected final newDirectBuffer(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;
    .locals 3

    .prologue
    .line 2
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    move-result v0

    if-nez v0, :cond_0

    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 4
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    move-result-object v1

    .line 6
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;->isDirectBufferPooled()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 7
    invoke-static {p1, p2, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->newDirectBuffer0(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1

    .line 8
    :cond_1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->threadLocalDirectBuffer()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object v2

    if-nez v2, :cond_2

    .line 9
    invoke-static {p1, p2, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->newDirectBuffer0(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    return-object p1

    .line 10
    :cond_2
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    move-result v1

    invoke-virtual {v2, p2, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writeBytes(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;II)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 11
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->safeRelease(Ljava/lang/Object;)V

    return-object v2
.end method

.method protected bridge synthetic newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;

    move-result-object v0

    return-object v0
.end method

.method protected abstract newUnsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe;
.end method

.method protected remoteAddress0()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->remote:Ljava/net/SocketAddress;

    .line 3
    return-object v0
.end method

.method resetCachedAddresses()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->localAddress()Ljava/net/InetSocketAddress;

    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->local:Ljava/net/SocketAddress;

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 11
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->remoteAddress()Ljava/net/InetSocketAddress;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->remote:Ljava/net/SocketAddress;

    .line 17
    return-void
.end method

.method protected setFlag(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isFlagSet(I)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 9
    or-int/2addr p1, v0

    .line 10
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->flags:I

    .line 12
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->modifyEvents()V

    .line 15
    :cond_0
    return-void
.end method

.method final shouldBreakEpollInReady(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isInputShutdown()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->inputClosedSeenErrorOnRead:Z

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->isAllowHalfClosure(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;)Z

    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 19
    :cond_0
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    return p1
.end method
