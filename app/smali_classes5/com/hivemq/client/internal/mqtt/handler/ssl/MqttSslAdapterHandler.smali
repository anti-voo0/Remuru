.class Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;
.source "MqttSslAdapterHandler.java"


# static fields
.field public static final NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private handshakeDone:Z

.field private final host:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final onError:Ljava/util/function/BiConsumer;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/BiConsumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field private final onSuccess:Ljava/util/function/Consumer;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Consumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;"
        }
    .end annotation
.end field

.field private final sslHandler:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ssl.adapter"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->NAME:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Ljava/lang/String;Ljavax/net/ssl/HostnameVerifier;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljavax/net/ssl/HostnameVerifier;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p4    # Ljava/util/function/Consumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Ljava/util/function/BiConsumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;",
            "Ljava/lang/String;",
            "Ljavax/net/ssl/HostnameVerifier;",
            "Ljava/util/function/Consumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;",
            "Ljava/util/function/BiConsumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelInboundHandlerAdapter;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->handshakeDone:Z

    .line 7
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->sslHandler:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 9
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->host:Ljava/lang/String;

    .line 11
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    .line 13
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->onSuccess:Ljava/util/function/Consumer;

    .line 15
    iput-object p5, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->onError:Ljava/util/function/BiConsumer;

    .line 17
    return-void
.end method

.method private handshakeComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->setHandshakeDone()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 7
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCompletionEvent;->isSuccess()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 13
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 16
    move-result-object p2

    .line 17
    invoke-interface {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 20
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    .line 22
    if-eqz p2, :cond_1

    .line 24
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->host:Ljava/lang/String;

    .line 26
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->sslHandler:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 28
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine()Ljavax/net/ssl/SSLEngine;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Ljavax/net/ssl/SSLEngine;->getSession()Ljavax/net/ssl/SSLSession;

    .line 35
    move-result-object v1

    .line 36
    invoke-interface {p2, v0, v1}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 39
    move-result p2

    .line 40
    if-eqz p2, :cond_0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->onError:Ljava/util/function/BiConsumer;

    .line 45
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 48
    move-result-object p1

    .line 49
    new-instance v0, Ljavax/net/ssl/SSLHandshakeException;

    .line 51
    const-string v1, "Hostname verification failed"

    .line 53
    invoke-direct {v0, v1}, Ljavax/net/ssl/SSLHandshakeException;-><init>(Ljava/lang/String;)V

    .line 56
    invoke-interface {p2, p1, v0}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    return-void

    .line 60
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->onSuccess:Ljava/util/function/Consumer;

    .line 62
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 65
    move-result-object p1

    .line 66
    invoke-interface {p2, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 69
    return-void

    .line 70
    :cond_2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->onError:Ljava/util/function/BiConsumer;

    .line 72
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslCompletionEvent;->cause()Ljava/lang/Throwable;

    .line 79
    move-result-object p2

    .line 80
    invoke-interface {v0, p1, p2}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 83
    :cond_3
    return-void
.end method

.method private setHandshakeDone()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->handshakeDone:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->handshakeDone:Z

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method


# virtual methods
.method public exceptionCaught(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 8
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->setHandshakeDone()Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->onError:Ljava/util/function/BiConsumer;

    .line 16
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1, p2}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    :cond_0
    return-void
.end method

.method public isSharable()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;->handshakeComplete(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandshakeCompletionEvent;)V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 14
    return-void
.end method
