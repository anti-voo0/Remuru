.class public interface abstract Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilder;
.super Ljava/lang/Object;
.source "MqttClientExecutorConfigBuilder.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilderBase;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilder$Nested;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilderBase<",
        "Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilder;",
        ">;"
    }
.end annotation


# virtual methods
.method public abstract build()Lcom/hivemq/client/mqtt/MqttClientExecutorConfig;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
