.class public interface abstract Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilterBuilder$Nested$End;
.super Ljava/lang/Object;
.source "MqttSharedTopicFilterBuilder.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilterBuilderBase$End;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/mqtt/datatypes/MqttSharedTopicFilterBuilder$Nested;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "End"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<P:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/mqtt/datatypes/MqttTopicFilterBuilderBase$End;"
    }
.end annotation


# virtual methods
.method public abstract applyTopicFilter()Ljava/lang/Object;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TP;"
        }
    .end annotation
.end method
