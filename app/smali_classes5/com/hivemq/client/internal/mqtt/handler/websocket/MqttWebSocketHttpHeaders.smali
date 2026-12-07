.class public Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketHttpHeaders;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;
.source "MqttWebSocketHttpHeaders.java"


# static fields
.field public static final HTTP_HEADERS:Ljava/lang/String;


# instance fields
.field private final httpHeaders:Ljava/util/Map;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "http.headers"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketHttpHeaders;->HTTP_HEADERS:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 0
    .param p1    # Ljava/util/Map;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketHttpHeaders;->httpHeaders:Ljava/util/Map;

    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/String;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 8
    return-void
.end method


# virtual methods
.method public write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketHttpHeaders;->httpHeaders:Ljava/util/Map;

    .line 10
    new-instance v2, Lcom/hivemq/client/internal/mqtt/handler/websocket/a;

    .line 12
    invoke-direct {v2, v0}, Lcom/hivemq/client/internal/mqtt/handler/websocket/a;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;)V

    .line 15
    invoke-interface {v1, v2}, Ljava/util/Map;->forEach(Ljava/util/function/BiConsumer;)V

    .line 18
    :cond_0
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;->write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V

    .line 21
    return-void
.end method
