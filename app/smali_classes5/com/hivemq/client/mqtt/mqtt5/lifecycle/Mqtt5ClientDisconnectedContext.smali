.class public interface abstract Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientDisconnectedContext;
.super Ljava/lang/Object;
.source "Mqtt5ClientDisconnectedContext.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedContext;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# virtual methods
.method public bridge synthetic getClientConfig()Lcom/hivemq/client/mqtt/MqttClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientDisconnectedContext;->getClientConfig()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;

    move-result-object v0

    return-object v0
.end method

.method public abstract getClientConfig()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public bridge synthetic getReconnector()Lcom/hivemq/client/mqtt/lifecycle/MqttClientReconnector;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientDisconnectedContext;->getReconnector()Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;

    move-result-object v0

    return-object v0
.end method

.method public abstract getReconnector()Lcom/hivemq/client/mqtt/mqtt5/lifecycle/Mqtt5ClientReconnector;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
