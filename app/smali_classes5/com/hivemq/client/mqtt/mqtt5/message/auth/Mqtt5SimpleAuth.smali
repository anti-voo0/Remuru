.class public interface abstract Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5SimpleAuth;
.super Ljava/lang/Object;
.source "Mqtt5SimpleAuth.java"


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# direct methods
.method public static builder()Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5SimpleAuthBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuthBuilder$Default;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/message/auth/MqttSimpleAuthBuilder$Default;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract getPassword()Ljava/util/Optional;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getUsername()Ljava/util/Optional;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/datatypes/MqttUtf8String;",
            ">;"
        }
    .end annotation
.end method
