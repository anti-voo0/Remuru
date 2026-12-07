.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;
.source "Socks4ProxyHandler.java"


# static fields
.field private static final AUTH_USERNAME:Ljava/lang/String;

.field private static final PROTOCOL:Ljava/lang/String;


# instance fields
.field private decoderName:Ljava/lang/String;

.field private encoderName:Ljava/lang/String;

.field private final username:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "socks4"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->PROTOCOL:Ljava/lang/String;

    const-string v0, "username"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->AUTH_USERNAME:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;-><init>(Ljava/net/SocketAddress;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;-><init>(Ljava/net/SocketAddress;)V

    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p2, 0x0

    .line 4
    :cond_0
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->username:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method protected addCodec(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->name()Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder;

    .line 11
    invoke-direct {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientDecoder;-><init>()V

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-interface {v0, p1, v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addBefore(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 18
    invoke-interface {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->context(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->name()Ljava/lang/String;

    .line 25
    move-result-object v1

    .line 26
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->decoderName:Ljava/lang/String;

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->decoderName:Ljava/lang/String;

    .line 35
    const-string v3, ".encoder"

    .line 37
    invoke-static {v1, v2, v3}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    move-result-object v1

    .line 41
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->encoderName:Ljava/lang/String;

    .line 43
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4ClientEncoder;

    .line 45
    invoke-interface {v0, p1, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addBefore(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 48
    return-void
.end method

.method public authScheme()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->username:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "username"

    .line 7
    return-object v0

    .line 8
    :cond_0
    const-string v0, "none"

    .line 10
    return-object v0
.end method

.method protected handleResponse(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandResponse;

    .line 3
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;

    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandStatus;

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    const-string v1, "status: "

    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p2
.end method

.method protected newInitialMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->destinationAddress()Ljava/net/SocketAddress;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/net/InetSocketAddress;

    .line 7
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->isUnresolved()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    :goto_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandRequest;

    .line 28
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandType;->CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandType;

    .line 30
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 33
    move-result p1

    .line 34
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->username:Ljava/lang/String;

    .line 36
    if-eqz v3, :cond_1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const-string v3, ""

    .line 41
    :goto_1
    invoke-direct {v1, v2, v0, p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/DefaultSocks4CommandRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4CommandType;Ljava/lang/String;ILjava/lang/String;)V

    .line 44
    return-object v1
.end method

.method public protocol()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "socks4"

    .line 3
    return-object v0
.end method

.method protected removeDecoder(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->decoderName:Ljava/lang/String;

    .line 7
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    return-void
.end method

.method protected removeEncoder(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->encoderName:Ljava/lang/String;

    .line 7
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    return-void
.end method

.method public username()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks4ProxyHandler;->username:Ljava/lang/String;

    .line 3
    return-object v0
.end method
