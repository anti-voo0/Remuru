.class public interface abstract Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent$Builder;
.super Ljava/lang/Object;
.source "ClientComponent.java"


# annotations
.annotation runtime Lcom/hivemq/client/internal/shaded/dagger/Subcomponent$Builder;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Builder"
.end annotation


# virtual methods
.method public abstract build()Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract clientConfig(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)Lcom/hivemq/client/internal/mqtt/ioc/ClientComponent$Builder;
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation runtime Lcom/hivemq/client/internal/shaded/dagger/BindsInstance;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
