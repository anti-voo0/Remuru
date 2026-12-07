.class public interface abstract Lcom/hivemq/client/mqtt/datatypes/MqttClientIdentifier;
.super Ljava/lang/Object;
.source "MqttClientIdentifier.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/datatypes/MqttUtf8String;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# direct methods
.method public static of(Ljava/lang/String;)Lcom/hivemq/client/mqtt/datatypes/MqttClientIdentifier;
    .locals 0
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;->of(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttClientIdentifierImpl;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public abstract mustBeAllowedByServer()Z
.end method
