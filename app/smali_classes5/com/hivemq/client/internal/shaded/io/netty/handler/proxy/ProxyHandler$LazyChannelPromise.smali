.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;
.source "ProxyHandler.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "LazyChannelPromise"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise<",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;

    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)V

    return-void
.end method


# virtual methods
.method protected executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;

    .line 11
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->executor()Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;

    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 22
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 25
    throw v0
.end method
