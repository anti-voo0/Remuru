.class public interface abstract Lcom/hivemq/client/mqtt/mqtt5/message/auth/Mqtt5EnhancedAuth;
.super Ljava/lang/Object;
.source "Mqtt5EnhancedAuth.java"


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# virtual methods
.method public abstract getData()Ljava/util/Optional;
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

.method public abstract getMethod()Lcom/hivemq/client/mqtt/datatypes/MqttUtf8String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
