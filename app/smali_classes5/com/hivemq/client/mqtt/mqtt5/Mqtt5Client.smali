.class public interface abstract Lcom/hivemq/client/mqtt/mqtt5/Mqtt5Client;
.super Ljava/lang/Object;
.source "Mqtt5Client.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttClient;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# direct methods
.method public static builder()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilder;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilder;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public bridge synthetic getConfig()Lcom/hivemq/client/mqtt/MqttClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/mqtt/mqtt5/Mqtt5Client;->getConfig()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;

    move-result-object v0

    return-object v0
.end method

.method public abstract getConfig()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract toAsync()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5AsyncClient;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract toBlocking()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5BlockingClient;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract toRx()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5RxClient;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
