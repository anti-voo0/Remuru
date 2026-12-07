.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/websocket/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;

.field public final synthetic b:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/b;->a:Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/b;->b:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/b;->a:Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/b;->b:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;->a(Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebsocketHandshakeHandler;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 8
    return-void
.end method
