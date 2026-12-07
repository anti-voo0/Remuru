.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;
.source "Socks5ProxyHandler.java"


# static fields
.field private static final AUTH_PASSWORD:Ljava/lang/String;

.field private static final INIT_REQUEST_NO_AUTH:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;

.field private static final INIT_REQUEST_PASSWORD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;

.field private static final PROTOCOL:Ljava/lang/String;


# instance fields
.field private decoderName:Ljava/lang/String;

.field private encoderName:Ljava/lang/String;

.field private final password:Ljava/lang/String;

.field private final username:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "password"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->AUTH_PASSWORD:Ljava/lang/String;

    const-string v0, "socks5"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->PROTOCOL:Ljava/lang/String;

    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5InitialRequest;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->NO_AUTH:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 5
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 8
    move-result-object v2

    .line 9
    invoke-direct {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5InitialRequest;-><init>(Ljava/lang/Iterable;)V

    .line 12
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->INIT_REQUEST_NO_AUTH:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;

    .line 14
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5InitialRequest;

    .line 16
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->PASSWORD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 18
    filled-new-array {v1, v2}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5InitialRequest;-><init>(Ljava/lang/Iterable;)V

    .line 29
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->INIT_REQUEST_PASSWORD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;

    .line 31
    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;-><init>(Ljava/net/SocketAddress;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;-><init>(Ljava/net/SocketAddress;)V

    const/4 p1, 0x0

    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    move-object p2, p1

    :cond_0
    if-eqz p3, :cond_1

    .line 4
    invoke-virtual {p3}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    move-object p3, p1

    .line 5
    :cond_1
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->username:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->password:Ljava/lang/String;

    return-void
.end method

.method private sendConnectCommand(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->destinationAddress()Ljava/net/SocketAddress;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/net/InetSocketAddress;

    .line 7
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->isUnresolved()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->DOMAIN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 15
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 18
    move-result-object v2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->isValidIpV4Address(Ljava/lang/String;)Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 34
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->IPv4:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/NetUtil;->isValidIpV6Address(Ljava/lang/String;)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 43
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;->IPv6:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;

    .line 45
    :goto_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 48
    move-result-object p1

    .line 49
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->decoderName:Ljava/lang/String;

    .line 51
    new-instance v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder;

    .line 53
    invoke-direct {v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponseDecoder;-><init>()V

    .line 56
    invoke-interface {p1, v3, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->replace(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 59
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandRequest;

    .line 61
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandType;->CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandType;

    .line 63
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getPort()I

    .line 66
    move-result v0

    .line 67
    invoke-direct {p1, v3, v1, v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5CommandRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandType;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Ljava/lang/String;I)V

    .line 70
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->sendToProxyServer(Ljava/lang/Object;)V

    .line 73
    return-void

    .line 74
    :cond_2
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 76
    new-instance v0, Ljava/lang/StringBuilder;

    .line 78
    const-string v1, "unknown address type: "

    .line 80
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->simpleClassName(Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    move-result-object v0

    .line 98
    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;-><init>(Ljava/lang/String;)V

    .line 101
    throw p1
.end method

.method private socksAuthMethod()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->username:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->password:Ljava/lang/String;

    .line 7
    if-nez v0, :cond_0

    .line 9
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->NO_AUTH:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 11
    return-object v0

    .line 12
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->PASSWORD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 14
    return-object v0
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
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder;

    .line 11
    invoke-direct {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponseDecoder;-><init>()V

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
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->decoderName:Ljava/lang/String;

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->decoderName:Ljava/lang/String;

    .line 35
    const-string v3, ".encoder"

    .line 37
    invoke-static {v1, v2, v3}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    move-result-object v1

    .line 41
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->encoderName:Ljava/lang/String;

    .line 43
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5ClientEncoder;

    .line 45
    invoke-interface {v0, p1, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addBefore(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 48
    return-void
.end method

.method public authScheme()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->socksAuthMethod()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->PASSWORD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    const-string v0, "password"

    .line 11
    return-object v0

    .line 12
    :cond_0
    const-string v0, "none"

    .line 14
    return-object v0
.end method

.method protected handleResponse(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponse;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_6

    .line 6
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponse;

    .line 8
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->socksAuthMethod()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponse;->authMethod()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 15
    move-result-object v2

    .line 16
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->NO_AUTH:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 18
    if-eq v2, v3, :cond_1

    .line 20
    if-ne v2, v0, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 25
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    const-string v1, "unexpected authMethod: "

    .line 29
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialResponse;->authMethod()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    move-result-object p2

    .line 47
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_1
    :goto_0
    if-ne v2, v3, :cond_2

    .line 53
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->sendConnectCommand(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->PASSWORD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 59
    if-ne v2, p2, :cond_5

    .line 61
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 64
    move-result-object p1

    .line 65
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->decoderName:Ljava/lang/String;

    .line 67
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthResponseDecoder;

    .line 69
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthResponseDecoder;-><init>()V

    .line 72
    invoke-interface {p1, p2, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->replace(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 75
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5PasswordAuthRequest;

    .line 77
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->username:Ljava/lang/String;

    .line 79
    const-string v0, ""

    .line 81
    if-eqz p2, :cond_3

    .line 83
    goto :goto_1

    .line 84
    :cond_3
    move-object p2, v0

    .line 85
    :goto_1
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->password:Ljava/lang/String;

    .line 87
    if-eqz v2, :cond_4

    .line 89
    move-object v0, v2

    .line 90
    :cond_4
    invoke-direct {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/DefaultSocks5PasswordAuthRequest;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->sendToProxyServer(Ljava/lang/Object;)V

    .line 96
    :goto_2
    return v1

    .line 97
    :cond_5
    new-instance p1, Ljava/lang/Error;

    .line 99
    invoke-direct {p1}, Ljava/lang/Error;-><init>()V

    .line 102
    throw p1

    .line 103
    :cond_6
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthResponse;

    .line 105
    if-eqz v0, :cond_8

    .line 107
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthResponse;

    .line 109
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthStatus;

    .line 112
    move-result-object v0

    .line 113
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthStatus;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthStatus;

    .line 115
    if-ne v0, v2, :cond_7

    .line 117
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->sendConnectCommand(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 120
    return v1

    .line 121
    :cond_7
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 123
    new-instance v0, Ljava/lang/StringBuilder;

    .line 125
    const-string v1, "authStatus: "

    .line 127
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 130
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5PasswordAuthStatus;

    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    move-result-object p2

    .line 141
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    move-result-object p2

    .line 145
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;-><init>(Ljava/lang/String;)V

    .line 148
    throw p1

    .line 149
    :cond_8
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponse;

    .line 151
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;

    .line 154
    move-result-object p1

    .line 155
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;

    .line 157
    if-ne p1, v0, :cond_9

    .line 159
    const/4 p1, 0x1

    .line 160
    return p1

    .line 161
    :cond_9
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;

    .line 163
    new-instance v0, Ljava/lang/StringBuilder;

    .line 165
    const-string v1, "status: "

    .line 167
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 170
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5CommandStatus;

    .line 173
    move-result-object p2

    .line 174
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 177
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    move-result-object p2

    .line 181
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 184
    move-result-object p2

    .line 185
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyConnectException;-><init>(Ljava/lang/String;)V

    .line 188
    throw p1
.end method

.method protected newInitialMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->socksAuthMethod()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;->PASSWORD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AuthMethod;

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->INIT_REQUEST_PASSWORD:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->INIT_REQUEST_NO_AUTH:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5InitialRequest;

    .line 14
    return-object p1
.end method

.method public password()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->password:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public protocol()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "socks5"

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->decoderName:Ljava/lang/String;

    .line 7
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->context(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->decoderName:Ljava/lang/String;

    .line 15
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 18
    :cond_0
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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->encoderName:Ljava/lang/String;

    .line 7
    invoke-interface {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 10
    return-void
.end method

.method public username()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/Socks5ProxyHandler;->username:Ljava/lang/String;

    .line 3
    return-object v0
.end method
