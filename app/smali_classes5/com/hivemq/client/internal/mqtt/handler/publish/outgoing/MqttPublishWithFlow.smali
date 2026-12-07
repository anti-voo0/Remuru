.class Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttPublishWithFlow;
.super Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttPubOrRelWithFlow;
.source "MqttPublishWithFlow.java"


# instance fields
.field private final publish:Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckFlow;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttPubOrRelWithFlow;-><init>(Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckFlow;)V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttPublishWithFlow;->publish:Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    .line 6
    return-void
.end method


# virtual methods
.method getPublish()Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttPublishWithFlow;->publish:Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;

    .line 3
    return-object v0
.end method
