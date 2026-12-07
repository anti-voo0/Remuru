.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;
.source "HttpProxyHandler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpProxyConnectException;
    }
.end annotation


# static fields
.field private static final AUTH_BASIC:Ljava/lang/String;

.field private static final PROTOCOL:Ljava/lang/String;


# instance fields
.field private final authorization:Ljava/lang/CharSequence;

.field private final codecWrapper:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;

.field private final ignoreDefaultPortsInConnectHostHeader:Z

.field private inboundHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

.field private final outboundHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

.field private final password:Ljava/lang/String;

.field private status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

.field private final username:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "basic"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->AUTH_BASIC:Ljava/lang/String;

    const-string v0, "http"

    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->PROTOCOL:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;-><init>(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;-><init>(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;Z)V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;-><init>(Ljava/net/SocketAddress;)V

    .line 4
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$1;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->codecWrapper:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;

    .line 5
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->username:Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->password:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->authorization:Ljava/lang/CharSequence;

    .line 8
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->outboundHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 9
    iput-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->ignoreDefaultPortsInConnectHostHeader:Z

    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 10
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;-><init>(Ljava/net/SocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V
    .locals 6

    .prologue
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;-><init>(Ljava/net/SocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/net/SocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;Z)V
    .locals 2

    .prologue
    .line 12
    const-string v0, "Basic "

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;-><init>(Ljava/net/SocketAddress;)V

    .line 13
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;

    const/4 v1, 0x0

    invoke-direct {p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$1;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->codecWrapper:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;

    .line 14
    const-string p1, "username"

    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->username:Ljava/lang/String;

    .line 15
    const-string p1, "password"

    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->password:Ljava/lang/String;

    .line 16
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p2, 0x3a

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->UTF_8:Ljava/nio/charset/Charset;

    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->copiedBuffer(Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p1

    const/4 p2, 0x0

    .line 17
    :try_start_0
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/base64/Base64;->encode(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 19
    :try_start_1
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->US_ASCII:Ljava/nio/charset/Charset;

    invoke-virtual {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->toString(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;-><init>(Ljava/lang/CharSequence;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->authorization:Ljava/lang/CharSequence;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 20
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 21
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->outboundHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 22
    iput-boolean p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->ignoreDefaultPortsInConnectHostHeader:Z

    return-void

    :catchall_0
    move-exception p1

    .line 23
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 24
    throw p1

    :catchall_1
    move-exception p2

    .line 25
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 26
    throw p2
.end method


# virtual methods
.method protected addCodec(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 3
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
    const/4 v1, 0x0

    .line 10
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->codecWrapper:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;

    .line 12
    invoke-interface {v0, p1, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addBefore(Ljava/lang/String;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 15
    return-void
.end method

.method public authScheme()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->authorization:Ljava/lang/CharSequence;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "basic"

    .line 7
    return-object v0

    .line 8
    :cond_0
    const-string v0, "none"

    .line 10
    return-object v0
.end method

.method protected handleResponse(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 3
    if-eqz p1, :cond_1

    .line 5
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 7
    if-nez p1, :cond_0

    .line 9
    move-object p1, p2

    .line 10
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 12
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 18
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->inboundHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpProxyConnectException;

    .line 27
    const-string p2, "too many responses"

    .line 29
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    move-result-object p2

    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-direct {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpProxyConnectException;-><init>(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    .line 37
    throw p1

    .line 38
    :cond_1
    :goto_0
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 40
    if-eqz p1, :cond_4

    .line 42
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 44
    if-eqz p2, :cond_3

    .line 46
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->code()I

    .line 49
    move-result p2

    .line 50
    const/16 v0, 0xc8

    .line 52
    if-ne p2, v0, :cond_2

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpProxyConnectException;

    .line 57
    new-instance p2, Ljava/lang/StringBuilder;

    .line 59
    const-string v0, "status: "

    .line 61
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->status:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 66
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 76
    move-result-object p2

    .line 77
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->inboundHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 79
    invoke-direct {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpProxyConnectException;-><init>(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    .line 82
    throw p1

    .line 83
    :cond_3
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpProxyConnectException;

    .line 85
    const-string p2, "missing response"

    .line 87
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/ProxyHandler;->exceptionMessage(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    move-result-object p2

    .line 91
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->inboundHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 93
    invoke-direct {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpProxyConnectException;-><init>(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    .line 96
    throw p1

    .line 97
    :cond_4
    :goto_1
    return p1
.end method

.method protected newInitialMessage(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)Ljava/lang/Object;
    .locals 9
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
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->formatHostnameForHttp(Ljava/net/InetSocketAddress;)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 14
    move-result p1

    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    const-string v2, ":"

    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object v6

    .line 35
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->ignoreDefaultPortsInConnectHostHeader:Z

    .line 37
    if-eqz v1, :cond_0

    .line 39
    const/16 v1, 0x50

    .line 41
    if-eq p1, v1, :cond_1

    .line 43
    const/16 v1, 0x1bb

    .line 45
    if-ne p1, v1, :cond_0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move-object v0, v6

    .line 49
    :cond_1
    :goto_0
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;

    .line 51
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->HTTP_1_1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    .line 53
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;->CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;

    .line 55
    sget-object v7, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 57
    const/4 v8, 0x0

    .line 58
    invoke-direct/range {v3 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultFullHttpRequest;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)V

    .line 61
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 64
    move-result-object p1

    .line 65
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->HOST:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 67
    invoke-virtual {p1, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 70
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->authorization:Ljava/lang/CharSequence;

    .line 72
    if-eqz p1, :cond_2

    .line 74
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 77
    move-result-object p1

    .line 78
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->PROXY_AUTHORIZATION:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 80
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->authorization:Ljava/lang/CharSequence;

    .line 82
    invoke-virtual {p1, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 85
    :cond_2
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->outboundHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 87
    if-eqz p1, :cond_3

    .line 89
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 92
    move-result-object p1

    .line 93
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->outboundHeaders:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 95
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->add(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 98
    :cond_3
    return-object v3
.end method

.method public password()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->password:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public protocol()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "http"

    .line 3
    return-object v0
.end method

.method protected removeDecoder(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->codecWrapper:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;

    .line 3
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->removeInboundHandler()V

    .line 8
    return-void
.end method

.method protected removeEncoder(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->codecWrapper:Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;

    .line 3
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler$HttpClientCodecWrapper;->codec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/CombinedChannelDuplexHandler;->removeOutboundHandler()V

    .line 8
    return-void
.end method

.method public username()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/proxy/HttpProxyHandler;->username:Ljava/lang/String;

    .line 3
    return-object v0
.end method
