.class public interface abstract Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilterBuilder$End;
.super Ljava/lang/Object;
.source "MqttSharedTopicFilterBuilder.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilterBuilderBase$End;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilterBuilder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "End"
.end annotation


# virtual methods
.method public abstract build()Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilter;
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
