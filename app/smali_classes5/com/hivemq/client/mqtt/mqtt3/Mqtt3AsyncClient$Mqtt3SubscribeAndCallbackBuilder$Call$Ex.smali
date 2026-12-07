.class public interface abstract Lcom/hivemq/client/mqtt/mqtt3/Mqtt3AsyncClient$Mqtt3SubscribeAndCallbackBuilder$Call$Ex;
.super Ljava/lang/Object;
.source "Mqtt3AsyncClient.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt3/Mqtt3AsyncClient$Mqtt3SubscribeAndCallbackBuilder$Call;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/mqtt/mqtt3/Mqtt3AsyncClient$Mqtt3SubscribeAndCallbackBuilder$Call;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Ex"
.end annotation


# virtual methods
.method public abstract executor(Ljava/util/concurrent/Executor;)Lcom/hivemq/client/mqtt/mqtt3/Mqtt3AsyncClient$Mqtt3SubscribeAndCallbackBuilder$Call$Ex;
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract manualAcknowledgement(Z)Lcom/hivemq/client/mqtt/mqtt3/Mqtt3AsyncClient$Mqtt3SubscribeAndCallbackBuilder$Call$Ex;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
