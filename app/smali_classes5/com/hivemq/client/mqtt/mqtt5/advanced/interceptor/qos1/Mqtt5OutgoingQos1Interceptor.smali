.class public interface abstract Lcom/hivemq/client/mqtt/mqtt5/advanced/interceptor/qos1/Mqtt5OutgoingQos1Interceptor;
.super Ljava/lang/Object;
.source "Mqtt5OutgoingQos1Interceptor.java"


# virtual methods
.method public abstract onPubAck(Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;Lcom/hivemq/client/mqtt/mqtt5/message/publish/puback/Mqtt5PubAck;)V
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/puback/Mqtt5PubAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method
