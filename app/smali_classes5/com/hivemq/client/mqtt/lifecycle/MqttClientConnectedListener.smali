.class public interface abstract Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedListener;
.super Ljava/lang/Object;
.source "MqttClientConnectedListener.java"


# annotations
.annotation runtime Ljava/lang/FunctionalInterface;
.end annotation


# virtual methods
.method public abstract onConnected(Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedContext;)V
    .param p1    # Lcom/hivemq/client/mqtt/lifecycle/MqttClientConnectedContext;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method
