.class public interface abstract Lcom/hivemq/client/mqtt/mqtt5/advanced/interceptor/qos2/Mqtt5IncomingQos2Interceptor;
.super Ljava/lang/Object;
.source "Mqtt5IncomingQos2Interceptor.java"


# virtual methods
.method public abstract onPubRel(Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;Lcom/hivemq/client/mqtt/mqtt5/message/publish/pubrel/Mqtt5PubRel;Lcom/hivemq/client/mqtt/mqtt5/message/publish/pubcomp/Mqtt5PubCompBuilder;)V
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/pubrel/Mqtt5PubRel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/pubcomp/Mqtt5PubCompBuilder;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method

.method public abstract onPublish(Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;Lcom/hivemq/client/mqtt/mqtt5/message/publish/pubrec/Mqtt5PubRecBuilder;)V
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/pubrec/Mqtt5PubRecBuilder;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method
