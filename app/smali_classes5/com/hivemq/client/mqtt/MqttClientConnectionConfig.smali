.class public interface abstract Lcom/hivemq/client/mqtt/MqttClientConnectionConfig;
.super Ljava/lang/Object;
.source "MqttClientConnectionConfig.java"


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# virtual methods
.method public abstract getKeepAlive()I
.end method

.method public abstract getTransportConfig()Lcom/hivemq/client/mqtt/MqttClientTransportConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract hasSimpleAuth()Z
.end method

.method public abstract hasWillPublish()Z
.end method
