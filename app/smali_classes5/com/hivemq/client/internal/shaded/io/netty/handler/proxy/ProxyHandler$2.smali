.class Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$2;
.super Ljava/lang/Object;
.source "ProxyHandler.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->sendInitialMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;)Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$LazyChannelPromise;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/DefaultPromise;->isDone()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;

    .line 15
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 17
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;

    .line 19
    const-string v3, "timeout"

    .line 21
    invoke-virtual {v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v2

    .line 25
    invoke-direct {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;-><init>(Ljava/lang/String;)V

    .line 28
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;Ljava/lang/Throwable;)V

    .line 31
    :cond_0
    return-void
.end method
