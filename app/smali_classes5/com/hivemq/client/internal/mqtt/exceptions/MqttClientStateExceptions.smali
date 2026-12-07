.class public final Lcom/hivemq/client/internal/mqtt/exceptions/MqttClientStateExceptions;
.super Ljava/lang/Object;
.source "MqttClientStateExceptions.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static alreadyConnected()Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;

    .line 3
    const-string v1, "MQTT client is already connected or connecting."

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;-><init>(Ljava/lang/String;)V

    .line 8
    return-object v0
.end method

.method public static notConnected()Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;

    .line 3
    const-string v1, "MQTT client is not connected."

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/mqtt/exceptions/MqttClientStateException;-><init>(Ljava/lang/String;)V

    .line 8
    return-object v0
.end method
