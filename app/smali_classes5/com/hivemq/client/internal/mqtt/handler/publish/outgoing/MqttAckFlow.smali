.class abstract Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckFlow;
.super Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;
.source "MqttAckFlow.java"


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)V

    .line 4
    return-void
.end method


# virtual methods
.method abstract acknowledged(J)V
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation
.end method

.method abstract onNext(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;)V
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation
.end method
