.class public interface abstract Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilder;
.super Ljava/lang/Object;
.source "MqttWebSocketConfigBuilder.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilder$Nested;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase<",
        "Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilder;",
        ">;"
    }
.end annotation


# virtual methods
.method public abstract build()Lcom/hivemq/client/mqtt/MqttWebSocketConfig;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
