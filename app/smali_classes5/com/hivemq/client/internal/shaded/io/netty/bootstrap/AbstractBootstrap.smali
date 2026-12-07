.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
.super Ljava/lang/Object;
.source "AbstractBootstrap.java"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap<",
        "TB;TC;>;C::",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Cloneable;"
    }
.end annotation


# static fields
.field private static final EMPTY_ATTRIBUTE_ARRAY:[Ljava/util/Map$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final EMPTY_OPTION_ARRAY:[Ljava/util/Map$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final attrs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private volatile channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory<",
            "+TC;>;"
        }
    .end annotation
.end field

.field volatile group:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

.field private volatile handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

.field private volatile localAddress:Ljava/net/SocketAddress;

.field private final options:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/util/Map$Entry;

    .line 4
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->EMPTY_OPTION_ARRAY:[Ljava/util/Map$Entry;

    .line 6
    new-array v0, v0, [Ljava/util/Map$Entry;

    .line 8
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->EMPTY_ATTRIBUTE_ARRAY:[Ljava/util/Map$Entry;

    .line 10
    return-void
.end method

.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    .line 3
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->attrs:Ljava/util/Map;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap<",
            "TB;TC;>;)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    .line 6
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->attrs:Ljava/util/Map;

    .line 7
    iget-object v2, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->group:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->group:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    .line 8
    iget-object v2, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;

    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;

    .line 9
    iget-object v2, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    iget-object v2, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->localAddress:Ljava/net/SocketAddress;

    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->localAddress:Ljava/net/SocketAddress;

    .line 11
    iget-object v2, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    monitor-enter v2

    .line 12
    :try_start_0
    iget-object v3, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    invoke-interface {v0, v3}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 13
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->attrs:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    return-void

    :catchall_0
    move-exception p1

    .line 15
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->doBind0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 4
    return-void
.end method

.method static copiedMap(Ljava/util/Map;)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Map<",
            "TK;TV;>;)",
            "Ljava/util/Map<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object p0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, Ljava/util/HashMap;

    .line 12
    invoke-direct {v0, p0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 15
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private doBind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->initAndRegister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    move-result-object v3

    .line 5
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 8
    move-result-object v4

    .line 9
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    return-object v3

    .line 16
    :cond_0
    invoke-interface {v3}, Ljava/util/concurrent/Future;->isDone()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->newPromise()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 25
    move-result-object v0

    .line 26
    invoke-static {v3, v4, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->doBind0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 29
    return-object v0

    .line 30
    :cond_1
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;

    .line 32
    invoke-direct {v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 35
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;

    .line 37
    move-object v1, p0

    .line 38
    move-object v5, p1

    .line 39
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$PendingRegistrationPromise;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;)V

    .line 42
    invoke-interface {v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 45
    return-object v2
.end method

.method private static doBind0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->eventLoop()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;

    .line 7
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 10
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    return-void
.end method

.method static newAttributesArray(Ljava/util/Map;)[Ljava/util/Map$Entry;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "*>;",
            "Ljava/lang/Object;",
            ">;)[",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->EMPTY_ATTRIBUTE_ARRAY:[Ljava/util/Map$Entry;

    invoke-interface {p0, v0}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/util/Map$Entry;

    return-object p0
.end method

.method static newOptionsArray(Ljava/util/Map;)[Ljava/util/Map$Entry;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;)[",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0, p0}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->EMPTY_OPTION_ARRAY:[Ljava/util/Map$Entry;

    invoke-interface {v0, v1}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/util/Map$Entry;

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    .line 4
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method private self()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method static setAttributes(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;[Ljava/util/Map$Entry;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "[",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "*>;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 5
    aget-object v2, p1, v1

    .line 7
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 10
    move-result-object v3

    .line 11
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;

    .line 13
    invoke-interface {p0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeMap;->attr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;)Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute;

    .line 16
    move-result-object v3

    .line 17
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/Attribute;->set(Ljava/lang/Object;)V

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method private static setChannelOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->config()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;->setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string v0, "Unknown channel option \'{}\' for channel \'{}\'"

    .line 13
    invoke-interface {p3, v0, p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    const-string v1, "Failed to set channel option \'{}\' with value \'{}\' for channel \'{}\'"

    .line 20
    filled-new-array {p1, p2, p0, v0}, [Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p3, v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 27
    :cond_0
    return-void
.end method

.method static setChannelOptions(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;[Ljava/util/Map$Entry;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "[",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, v0, :cond_0

    .line 5
    aget-object v2, p1, v1

    .line 7
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 10
    move-result-object v3

    .line 11
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 13
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    invoke-static {p0, v3, v2, p2}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->setChannelOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;)V

    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method


# virtual methods
.method public attr(Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "TT;>;TT;)TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    if-nez p2, :cond_0

    .line 8
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->attrs:Ljava/util/Map;

    .line 10
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->attrs:Ljava/util/Map;

    .line 16
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    :goto_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->self()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method final attrs()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->attrs:Ljava/util/Map;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->copiedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method final attrs0()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->attrs:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method public bind()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->localAddress:Ljava/net/SocketAddress;

    if-eqz v0, :cond_0

    .line 3
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->doBind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object v0

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "localAddress not set"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public bind(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 5
    new-instance v0, Ljava/net/InetSocketAddress;

    invoke-direct {v0, p1}, Ljava/net/InetSocketAddress;-><init>(I)V

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public bind(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 0

    .prologue
    .line 6
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SocketUtils;->socketAddress(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public bind(Ljava/net/InetAddress;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 7
    new-instance v0, Ljava/net/InetSocketAddress;

    invoke-direct {v0, p1, p2}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public bind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 9
    const-string v0, "localAddress"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/net/SocketAddress;

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->doBind(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    move-result-object p1

    return-object p1
.end method

.method public channel(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+TC;>;)TB;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ReflectiveChannelFactory;

    .line 3
    const-string v1, "channelClass"

    .line 5
    invoke-static {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/lang/Class;

    .line 11
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ReflectiveChannelFactory;-><init>(Ljava/lang/Class;)V

    .line 14
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public channelFactory(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory<",
            "+TC;>;)TB;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    const-string v0, "channelFactory"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;

    if-nez v0, :cond_0

    .line 3
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;

    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->self()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    move-result-object p1

    return-object p1

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "channelFactory set already"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public channelFactory(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory<",
            "+TC;>;)TB;"
        }
    .end annotation

    .prologue
    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    move-result-object p1

    return-object p1
.end method

.method final channelFactory()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory<",
            "+TC;>;"
        }
    .end annotation

    .prologue
    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;

    return-object v0
.end method

.method public abstract clone()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->clone()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    move-result-object v0

    return-object v0
.end method

.method public abstract config()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig<",
            "TB;TC;>;"
        }
    .end annotation
.end method

.method public group(Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "group"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->group:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    if-nez v0, :cond_0

    .line 3
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->group:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->self()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    move-result-object p1

    return-object p1

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "group set already"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final group()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->group:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    return-object v0
.end method

.method public handler(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "handler"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->self()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    move-result-object p1

    return-object p1
.end method

.method final handler()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->handler:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    return-object v0
.end method

.method abstract init(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method final initAndRegister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;

    .line 4
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;->newChannel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->init(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->config()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig;->group()Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;->register(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->cause()Ljava/lang/Throwable;

    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isRegistered()Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_0

    .line 35
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 38
    return-object v1

    .line 39
    :cond_0
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->closeForcibly()V

    .line 46
    :cond_1
    return-object v1

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    if-eqz v0, :cond_2

    .line 50
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;

    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel$Unsafe;->closeForcibly()V

    .line 57
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;

    .line 59
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 61
    invoke-direct {v2, v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 64
    invoke-virtual {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 67
    move-result-object v0

    .line 68
    return-object v0

    .line 69
    :cond_2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;

    .line 71
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel;

    .line 73
    invoke-direct {v2}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/FailedChannel;-><init>()V

    .line 76
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GlobalEventExecutor;

    .line 78
    invoke-direct {v0, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 81
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 84
    move-result-object v0

    .line 85
    return-object v0
.end method

.method public localAddress(I)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TB;"
        }
    .end annotation

    .prologue
    .line 3
    new-instance v0, Ljava/net/InetSocketAddress;

    invoke-direct {v0, p1}, Ljava/net/InetSocketAddress;-><init>(I)V

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->localAddress(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    move-result-object p1

    return-object p1
.end method

.method public localAddress(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)TB;"
        }
    .end annotation

    .prologue
    .line 4
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SocketUtils;->socketAddress(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->localAddress(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    move-result-object p1

    return-object p1
.end method

.method public localAddress(Ljava/net/InetAddress;I)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/InetAddress;",
            "I)TB;"
        }
    .end annotation

    .prologue
    .line 5
    new-instance v0, Ljava/net/InetSocketAddress;

    invoke-direct {v0, p1, p2}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->localAddress(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    move-result-object p1

    return-object p1
.end method

.method public localAddress(Ljava/net/SocketAddress;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/SocketAddress;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->localAddress:Ljava/net/SocketAddress;

    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->self()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    move-result-object p1

    return-object p1
.end method

.method final localAddress()Ljava/net/SocketAddress;
    .locals 1

    .prologue
    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->localAddress:Ljava/net/SocketAddress;

    return-object v0
.end method

.method final newAttributesArray()[Ljava/util/Map$Entry;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/AttributeKey<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->attrs0()Ljava/util/Map;

    move-result-object v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->newAttributesArray(Ljava/util/Map;)[Ljava/util/Map$Entry;

    move-result-object v0

    return-object v0
.end method

.method final newOptionsArray()[Ljava/util/Map$Entry;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->newOptionsArray(Ljava/util/Map;)[Ljava/util/Map$Entry;

    move-result-object v0

    return-object v0
.end method

.method public option(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "TT;>;TT;)TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "option"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    .line 8
    monitor-enter v0

    .line 9
    if-nez p2, :cond_0

    .line 11
    :try_start_0
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    .line 13
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    .line 21
    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->self()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p1
.end method

.method final options()Ljava/util/Map;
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    .line 6
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->copiedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 9
    move-result-object v1

    .line 10
    monitor-exit v0

    .line 11
    return-object v1

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    throw v1
.end method

.method final options0()Ljava/util/Map;
    .locals 1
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->options:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method public register()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->initAndRegister()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const/16 v1, 0x28

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->config()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrapConfig;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    const/16 v1, 0x29

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    return-object v0
.end method

.method public validate()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->group:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoopGroup;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->channelFactory:Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/ChannelFactory;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;->self()Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/AbstractBootstrap;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    const-string v1, "channel or channelFactory not set"

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0

    .line 22
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 24
    const-string v1, "group not set"

    .line 26
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw v0
.end method
