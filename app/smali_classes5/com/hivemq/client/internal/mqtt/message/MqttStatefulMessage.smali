.class public abstract Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;
.super Ljava/lang/Object;
.source "MqttStatefulMessage.java"

# interfaces
.implements Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage$WithId;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<M:",
        "Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/mqtt/message/MqttMessage$WithUserProperties;"
    }
.end annotation


# instance fields
.field private final statelessMessage:Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TM;"
        }
    .end annotation
.end field


# direct methods
.method protected constructor <init>(Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TM;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->statelessMessage:Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 6
    return-void
.end method


# virtual methods
.method public getType()Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->statelessMessage:Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5Message;->getType()Lcom/hivemq/client/mqtt/mqtt5/message/Mqtt5MessageType;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getUserProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->statelessMessage:Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;->getUserProperties()Lcom/hivemq/client/internal/mqtt/datatypes/MqttUserPropertiesImpl;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public stateless()Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TM;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->statelessMessage:Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 3
    return-object v0
.end method

.method protected toAttributeString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "stateless="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/message/MqttStatefulMessage;->statelessMessage:Lcom/hivemq/client/internal/mqtt/message/MqttMessageWithUserProperties;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method
