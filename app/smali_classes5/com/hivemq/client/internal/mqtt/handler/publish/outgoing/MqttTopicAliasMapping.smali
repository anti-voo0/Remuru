.class public interface abstract Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttTopicAliasMapping;
.super Ljava/lang/Object;
.source "MqttTopicAliasMapping.java"


# virtual methods
.method public abstract getTopicAliasMaximum()I
.end method

.method public abstract onPublish(Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;)I
    .param p1    # Lcom/hivemq/client/internal/mqtt/datatypes/MqttTopicImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method
