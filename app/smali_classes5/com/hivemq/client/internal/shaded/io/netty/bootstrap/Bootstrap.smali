.class public Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
.super Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
.source "Bootstrap.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap<",
        "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
        ">;"
    }
.end annotation


# static fields
.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final config:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

.field private volatile disableResolver:Z

.field private externalResolver:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;

.field private volatile remoteAddress:Ljava/net/SocketAddress;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;-><init>()V

    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->config:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;)V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;)V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->config:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    .line 5
    iget-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->externalResolver:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->externalResolver:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;

    .line 6
    iget-boolean v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->disableResolver:Z

    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->disableResolver:Z

    .line 7
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->remoteAddress:Ljava/net/SocketAddress;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->remoteAddress:Ljava/net/SocketAddress;

    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doResolveAndConnect0(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic access$100(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method private static doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 3

    .prologue
    .line 1
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;

    .line 11
    invoke-direct {v2, p1, v0, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$3;-><init>(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 14
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 17
    return-void
.end method

.method private doResolveAndConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->initAndRegister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 8
    move-result-object v4

    .line 9
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->isSuccess()Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 21
    return-object v0

    .line 22
    :cond_0
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 25
    move-result-object v0

    .line 26
    invoke-direct {p0, v4, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doResolveAndConnect0(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_1
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;

    .line 33
    invoke-direct {v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 36
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$1;

    .line 38
    move-object v2, p0

    .line 39
    move-object v5, p1

    .line 40
    move-object v6, p2

    .line 41
    invoke-direct/range {v1 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Ljava/net/SocketAddress;)V

    .line 44
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 47
    return-object v3
.end method

.method private doResolveAndConnect0(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->disableResolver:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 8
    return-object p4

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 14
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    :try_start_1
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->externalResolver:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;

    .line 17
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;->getOrDefault(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;)Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;->getResolver(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;

    .line 24
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 25
    :try_start_2
    invoke-interface {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;->isSupported(Ljava/net/SocketAddress;)Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_4

    .line 31
    invoke-interface {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;->isResolved(Ljava/net/SocketAddress;)Z

    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-interface {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;->resolve(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 41
    move-result-object p2

    .line 42
    invoke-interface {p2}, Ljava/util/concurrent/Future;->isDone()Z

    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 48
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_2

    .line 54
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 57
    invoke-interface {p4, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 60
    return-object p4

    .line 61
    :cond_2
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->getNow()Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Ljava/net/SocketAddress;

    .line 67
    invoke-static {p1, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 70
    return-object p4

    .line 71
    :cond_3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;

    .line 73
    invoke-direct {v0, p0, p1, p4, p3}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/net/SocketAddress;)V

    .line 76
    invoke-interface {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 79
    return-object p4

    .line 80
    :cond_4
    :goto_0
    invoke-static {p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 83
    return-object p4

    .line 84
    :catchall_1
    move-exception p2

    .line 85
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 88
    invoke-interface {p4, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 91
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 92
    return-object p1

    .line 93
    :goto_1
    invoke-interface {p4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 96
    return-object p4
.end method


# virtual methods
.method public bridge synthetic clone()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->clone()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    move-result-object v0

    return-object v0
.end method

.method public clone()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 1

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;)V

    return-object v0
.end method

.method public clone(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 1

    .prologue
    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;)V

    .line 5
    iput-object p1, v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->group:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->clone()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic config()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->config()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    move-result-object v0

    return-object v0
.end method

.method public final config()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->config:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    return-object v0
.end method

.method public connect()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->remoteAddress:Ljava/net/SocketAddress;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->config:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig;->localAddress()Ljava/net/SocketAddress;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doResolveAndConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "remoteAddress not set"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public connect(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 5
    invoke-static {p1, p2}, Ljava/net/InetSocketAddress;->createUnresolved(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/InetAddress;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 6
    new-instance v0, Ljava/net/InetSocketAddress;

    invoke-direct {v0, p1, p2}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 7
    const-string v0, "remoteAddress"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->config:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig;->localAddress()Ljava/net/SocketAddress;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doResolveAndConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 10
    const-string v0, "remoteAddress"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    .line 12
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->doResolveAndConnect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public disableResolver()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->externalResolver:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->disableResolver:Z

    .line 7
    return-object p0
.end method

.method init(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 4

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->config:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    .line 7
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x1

    .line 12
    new-array v2, v2, [Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 14
    const/4 v3, 0x0

    .line 15
    aput-object v1, v2, v3

    .line 17
    invoke-interface {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast([Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 20
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->newOptionsArray()[Ljava/util/Map$Entry;

    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 26
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->setChannelOptions(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;[Ljava/util/Map$Entry;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V

    .line 29
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->newAttributesArray()[Ljava/util/Map$Entry;

    .line 32
    move-result-object v0

    .line 33
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->setAttributes(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;[Ljava/util/Map$Entry;)V

    .line 36
    return-void
.end method

.method public remoteAddress(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 0

    .prologue
    .line 2
    invoke-static {p1, p2}, Ljava/net/InetSocketAddress;->createUnresolved(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->remoteAddress:Ljava/net/SocketAddress;

    return-object p0
.end method

.method public remoteAddress(Ljava/net/InetAddress;I)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 1

    .prologue
    .line 3
    new-instance v0, Ljava/net/InetSocketAddress;

    invoke-direct {v0, p1, p2}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->remoteAddress:Ljava/net/SocketAddress;

    return-object p0
.end method

.method public remoteAddress(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->remoteAddress:Ljava/net/SocketAddress;

    return-object p0
.end method

.method final remoteAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->remoteAddress:Ljava/net/SocketAddress;

    return-object v0
.end method

.method public resolver(Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup<",
            "*>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;"
        }
    .end annotation

    .prologue
    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;)V

    move-object p1, v0

    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->externalResolver:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->disableResolver:Z

    return-object p0
.end method

.method final resolver()Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 3
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->disableResolver:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->externalResolver:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;->getOrDefault(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;)Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;

    move-result-object v0

    return-object v0
.end method

.method public validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
    .locals 2

    .prologue
    .line 2
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;->config:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/BootstrapConfig;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig;->handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object p0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "handler not set"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
