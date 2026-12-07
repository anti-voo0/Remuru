.class public interface abstract Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5WillPublish;
.super Ljava/lang/Object;
.source "Mqtt5WillPublish.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# static fields
.field public static final DEFAULT_DELAY_INTERVAL:J


# direct methods
.method public static builder()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5WillPublishBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillDefault;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishBuilder$WillDefault;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract extendAsWill()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5WillPublishBuilder$Complete;
.end method

.method public abstract getDelayInterval()J
.end method
