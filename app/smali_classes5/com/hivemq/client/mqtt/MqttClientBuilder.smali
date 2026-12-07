.class public interface abstract Lcom/hivemq/client/mqtt/MqttClientBuilder;
.super Ljava/lang/Object;
.source "MqttClientBuilder.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttClientBuilderBase;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/mqtt/MqttClientBuilderBase<",
        "Lcom/hivemq/client/mqtt/MqttClientBuilder;",
        ">;"
    }
.end annotation


# virtual methods
.method public abstract useMqttVersion3()Lcom/hivemq/client/mqtt/mqtt3/Mqtt3ClientBuilder;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract useMqttVersion5()Lcom/hivemq/client/mqtt/mqtt5/Mqtt5ClientBuilder;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
