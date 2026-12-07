.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/connect/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

.field public final synthetic b:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

.field public final synthetic c:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

.field public final synthetic d:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/d;->a:Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/d;->b:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/d;->c:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 10
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/d;->d:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/d;->a:Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/d;->b:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/d;->c:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 7
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/d;->d:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->f(Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;)V

    .line 12
    return-void
.end method
