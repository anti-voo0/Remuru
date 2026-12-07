.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/connect/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/BiConsumer;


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
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/a;->a:Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/a;->b:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/a;->c:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 10
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/a;->d:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/a;->a:Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/a;->b:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 5
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/a;->c:Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;

    .line 7
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/a;->d:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 9
    move-object v5, p2

    .line 10
    check-cast v5, Ljava/lang/Throwable;

    .line 12
    move-object v4, p1

    .line 13
    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckSingle;->e(Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientReconnector;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 16
    return-void
.end method
