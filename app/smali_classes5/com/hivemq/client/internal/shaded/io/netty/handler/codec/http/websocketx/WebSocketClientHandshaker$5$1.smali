.class Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5$1;
.super Ljava/lang/Object;
.source "WebSocketClientHandshaker.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;->operationComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->isActive()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;

    .line 13
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;->val$invoker:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;

    .line 15
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;

    .line 20
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$5;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->access$102(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;Z)Z

    .line 26
    :cond_0
    return-void
.end method
