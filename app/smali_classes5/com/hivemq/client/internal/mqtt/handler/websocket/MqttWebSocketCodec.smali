.class public Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;
.source "MqttWebSocketCodec.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler$Sharable;
.end annotation

.annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Singleton;
.end annotation


# static fields
.field public static final NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ws.mqtt"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;->NAME:Ljava/lang/String;

    return-void
.end method

.method constructor <init>()V
    .locals 0
    .annotation runtime Lcom/hivemq/client/internal/shaded/javax/inject/Inject;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelDuplexHandler;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public channelRead(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 2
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
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    .line 3
    if-eqz v0, :cond_5

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/WebSocketFrame;

    .line 8
    instance-of v1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    .line 10
    if-nez v1, :cond_4

    .line 12
    instance-of v1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/ContinuationWebSocketFrame;

    .line 14
    if-eqz v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    instance-of v1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/TextWebSocketFrame;

    .line 19
    if-eqz v1, :cond_1

    .line 21
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->release()Z

    .line 24
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 27
    move-result-object p1

    .line 28
    const-string p2, "Must not receive text websocket frames"

    .line 30
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectUtil;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/String;)V

    .line 33
    return-void

    .line 34
    :cond_1
    instance-of v1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/CloseWebSocketFrame;

    .line 36
    if-eqz v1, :cond_2

    .line 38
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->release()Z

    .line 41
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 44
    return-void

    .line 45
    :cond_2
    instance-of p2, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/PingWebSocketFrame;

    .line 47
    if-eqz p2, :cond_3

    .line 49
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->channel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 52
    move-result-object p1

    .line 53
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/PongWebSocketFrame;

    .line 55
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 58
    move-result-object v0

    .line 59
    invoke-direct {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/PongWebSocketFrame;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 62
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->writeAndFlush(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 65
    return-void

    .line 66
    :cond_3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->release()Z

    .line 69
    return-void

    .line 70
    :cond_4
    :goto_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/DefaultByteBufHolder;->content()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 73
    move-result-object p2

    .line 74
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 77
    return-void

    .line 78
    :cond_5
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 81
    return-void
.end method

.method public isSharable()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;

    .line 7
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 9
    invoke-direct {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/websocketx/BinaryWebSocketFrame;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 12
    invoke-interface {p1, v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 19
    return-void
.end method
