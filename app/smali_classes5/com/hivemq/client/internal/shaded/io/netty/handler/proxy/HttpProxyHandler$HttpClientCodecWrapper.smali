.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;
.super Ljava/lang/Object;
.source "HttpProxyHandler.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandler;
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "HttpClientCodecWrapper"
.end annotation


# instance fields
.field final codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;-><init>()V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$1;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;-><init>()V

    return-void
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->bind(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->channelActive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->channelInactive(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->channelReadComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->channelRegistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->channelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->channelWritabilityChanged(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->connect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->handlerAdded(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->handlerRemoved(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
    return-void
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->read(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 6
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 6
    return-void
.end method
