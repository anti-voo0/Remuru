.class public interface abstract Lcom/hivemq/client/mqtt/mqtt3/message/connect/connack/Mqtt3ConnAck;
.super Ljava/lang/Object;
.source "Mqtt3ConnAck.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt3/message/Mqtt3Message;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# virtual methods
.method public abstract getReturnCode()Lcom/hivemq/client/mqtt/mqtt3/message/connect/connack/Mqtt3ConnAckReturnCode;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public getType()Lcom/hivemq/client/mqtt/mqtt3/message/Mqtt3MessageType;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/mqtt/mqtt3/message/Mqtt3MessageType;->CONNACK:Lcom/hivemq/client/mqtt/mqtt3/message/Mqtt3MessageType;

    .line 3
    return-object v0
.end method

.method public abstract isSessionPresent()Z
.end method
