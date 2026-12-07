.class public interface abstract Lcom/hivemq/client/mqtt/lifecycle/MqttClientAutoReconnect;
.super Ljava/lang/Object;
.source "MqttClientAutoReconnect.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/lifecycle/MqttClientDisconnectedListener;


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# static fields
.field public static final DEFAULT_MAX_DELAY_S:J = 0x78L

.field public static final DEFAULT_START_DELAY_S:J = 0x1L


# direct methods
.method public static builder()Lcom/hivemq/client/mqtt/lifecycle/MqttClientAutoReconnectBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientAutoReconnectImplBuilder$Default;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientAutoReconnectImplBuilder$Default;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract extend()Lcom/hivemq/client/mqtt/lifecycle/MqttClientAutoReconnectBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getInitialDelay(Ljava/util/concurrent/TimeUnit;)J
    .param p1    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method

.method public abstract getMaxDelay(Ljava/util/concurrent/TimeUnit;)J
    .param p1    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method
