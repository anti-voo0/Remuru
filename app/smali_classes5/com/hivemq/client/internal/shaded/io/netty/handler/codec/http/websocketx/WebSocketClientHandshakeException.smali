.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketHandshakeException;
.source "WebSocketClientHandshakeException.java"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private final response:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;-><init>(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;)V
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketHandshakeException;-><init>(Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 3
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpResponse;

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->protocolVersion()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    move-result-object v0

    .line 4
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    move-result-object v1

    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object p2

    invoke-direct {p1, v0, v1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpResponse;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;->response:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    return-void

    :cond_0
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;->response:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    return-void
.end method


# virtual methods
.method public response()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketClientHandshakeException;->response:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 3
    return-object v0
.end method
