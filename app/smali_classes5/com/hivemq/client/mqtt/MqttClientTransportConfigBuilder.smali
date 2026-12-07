.class public interface abstract Lcom/hivemq/client/mqtt/MqttClientTransportConfigBuilder;
.super Ljava/lang/Object;
.source "MqttClientTransportConfigBuilder.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttClientTransportConfigBuilderBase;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/mqtt/MqttClientTransportConfigBuilder$Nested;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/mqtt/MqttClientTransportConfigBuilderBase<",
        "Lcom/hivemq/client/mqtt/MqttClientTransportConfigBuilder;",
        ">;"
    }
.end annotation


# virtual methods
.method public abstract build()Lcom/hivemq/client/mqtt/MqttClientTransportConfig;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
