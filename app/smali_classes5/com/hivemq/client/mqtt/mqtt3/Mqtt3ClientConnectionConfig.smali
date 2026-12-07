.class public interface abstract Lcom/hivemq/client/mqtt/mqtt3/Mqtt3ClientConnectionConfig;
.super Ljava/lang/Object;
.source "Mqtt3ClientConnectionConfig.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttClientConnectionConfig;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/mqtt/mqtt3/Mqtt3ClientConnectionConfig$RestrictionsForClient;
    }
.end annotation


# virtual methods
.method public abstract getRestrictionsForClient()Lcom/hivemq/client/mqtt/mqtt3/Mqtt3ClientConnectionConfig$RestrictionsForClient;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
