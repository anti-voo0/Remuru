.class public interface abstract Lcom/hivemq/client/mqtt/datatypes/MqttUtf8String;
.super Ljava/lang/Object;
.source "MqttUtf8String.java"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/hivemq/client/mqtt/datatypes/MqttUtf8String;",
        ">;"
    }
.end annotation


# direct methods
.method public static of(Ljava/lang/String;)Lcom/hivemq/client/mqtt/datatypes/MqttUtf8String;
    .locals 0
    .param p0    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;->of(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/datatypes/MqttUtf8StringImpl;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public abstract containsShouldNotCharacters()Z
.end method

.method public abstract toByteBuffer()Ljava/nio/ByteBuffer;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
