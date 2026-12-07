.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/auth/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;

.field public final synthetic b:Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/i;->a:Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/i;->b:Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/i;->a:Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/i;->b:Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 7
    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;->n(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/connack/MqttConnAck;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 10
    return-void
.end method
