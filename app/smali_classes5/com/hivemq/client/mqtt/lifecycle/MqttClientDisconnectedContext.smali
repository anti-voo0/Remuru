.class public interface abstract Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedContext;
.super Ljava/lang/Object;
.source "MqttClientDisconnectedContext.java"


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# virtual methods
.method public abstract getCause()Ljava/lang/Throwable;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getClientConfig()Lcom/hivemq/client/mqtt/MqttClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getReconnector()Lcom/hivemq/client/mqtt/lifecycle/MqttClientReconnector;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getSource()Lcom/hivemq/client/mqtt/lifecycle/MqttDisconnectSource;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
