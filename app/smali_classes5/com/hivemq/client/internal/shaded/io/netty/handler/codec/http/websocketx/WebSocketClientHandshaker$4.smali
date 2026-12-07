.class Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;
.source "WebSocketClientHandshaker.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->processHandshake(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private fullHttpResponse:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

.field final synthetic val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 7
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;-><init>()V

    .line 10
    return-void
.end method

.method private handleHandshakeResponse(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;)V
    .locals 6

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 12
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 14
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->tryFinishHandshake(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;)V

    .line 17
    return-void

    .line 18
    :cond_0
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->fullHttpResponse:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->fullHttpResponse:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 27
    :try_start_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 34
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->tryFinishHandshake(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    move-object p1, v0

    .line 43
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 46
    throw p1

    .line 47
    :cond_1
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 49
    if-eqz p1, :cond_2

    .line 51
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 53
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;

    .line 55
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->protocolVersion()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    .line 58
    move-result-object v1

    .line 59
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 62
    move-result-object v2

    .line 63
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 65
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 68
    move-result-object v4

    .line 69
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/EmptyHttpHeaders;

    .line 71
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    .line 74
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->fullHttpResponse:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 76
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->isFailure()Z

    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_2

    .line 86
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->fullHttpResponse:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 88
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->decoderResult()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 91
    move-result-object p2

    .line 92
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 95
    :cond_2
    return-void
.end method

.method private releaseFullHttpResponse()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->fullHttpResponse:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->fullHttpResponse:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 11
    :cond_0
    return-void
.end method

.method private tryFinishHandshake(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;)V
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->val$channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    invoke-virtual {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker;->finishHandshake(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;)V

    .line 8
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 10
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setSuccess()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 17
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 20
    return-void
.end method


# virtual methods
.method public channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 11
    new-instance v1, Ljava/nio/channels/ClosedChannelException;

    .line 13
    invoke-direct {v1}, Ljava/nio/channels/ClosedChannelException;-><init>()V

    .line 16
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Promise;->tryFailure(Ljava/lang/Throwable;)Z

    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelInactive()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->releaseFullHttpResponse()V

    .line 28
    return-void

    .line 29
    :goto_1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->releaseFullHttpResponse()V

    .line 32
    throw p1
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
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    :try_start_0
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;

    .line 8
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->handleHandshakeResponse(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 19
    throw p1

    .line 20
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;->channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 23
    return-void
.end method

.method public exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 8
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 10
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 13
    return-void
.end method

.method public handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4;->releaseFullHttpResponse()V

    .line 4
    return-void
.end method
