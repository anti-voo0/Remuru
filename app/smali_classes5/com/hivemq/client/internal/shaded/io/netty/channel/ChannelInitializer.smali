.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;
.source "ChannelInitializer.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler$Sharable;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<C::",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;"
    }
.end annotation


# static fields
.field private static final logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;


# instance fields
.field private final initMap:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLoggerFactory;->getInstance(Ljava/lang/Class;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 9
    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->initMap:Ljava/util/Set;

    .line 15
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;)Ljava/util/Set;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->initMap:Ljava/util/Set;

    .line 3
    return-object p0
.end method

.method private initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->initMap:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 2
    :try_start_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    :goto_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    invoke-interface {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    goto :goto_1

    :catchall_0
    move-exception v0

    .line 5
    :try_start_1
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 6
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    :goto_1
    const/4 p1, 0x1

    return p1

    :catchall_1
    move-exception v0

    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    move-result v1

    if-nez v1, :cond_1

    .line 7
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    move-result-object p1

    invoke-interface {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 8
    :cond_1
    throw v0

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method private removeState(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->isRemoved()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->initMap:Ljava/util/Set;

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer$1;

    .line 19
    invoke-direct {v1, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 22
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 25
    return-void
.end method


# virtual methods
.method public final channelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 14
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->removeState(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRegistered()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 21
    return-void
.end method

.method public exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->logger:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->isWarnEnabled()Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    const-string v2, "Failed to initialize a channel. Closing: "

    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v0, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 33
    return-void
.end method

.method public handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isRegistered()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->removeState(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 20
    :cond_0
    return-void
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInitializer;->initMap:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method protected abstract initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TC;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
