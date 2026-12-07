.class public abstract Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage$WithId;
.super Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;
.source "MqttStatefulMessage.java"

# interfaces
.implements Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithId;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "WithId"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<M:",
        "Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;",
        ">",
        "Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage<",
        "TM;>;",
        "Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithId;"
    }
.end annotation


# instance fields
.field private final packetIdentifier:I


# direct methods
.method protected constructor <init>(Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;I)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TM;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;-><init>(Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;)V

    .line 4
    iput p2, p0, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage$WithId;->packetIdentifier:I

    .line 6
    return-void
.end method


# virtual methods
.method public getPacketIdentifier()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage$WithId;->packetIdentifier:I

    .line 3
    return v0
.end method

.method protected toAttributeString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-super {p0}, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->toAttributeString()Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", packetIdentifier="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage$WithId;->packetIdentifier:I

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method
