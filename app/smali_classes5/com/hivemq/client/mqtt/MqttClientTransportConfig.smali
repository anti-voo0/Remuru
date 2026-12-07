.class public interface abstract Lcom/hivemq/client/mqtt/MqttClientTransportConfig;
.super Ljava/lang/Object;
.source "MqttClientTransportConfig.java"


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# static fields
.field public static final DEFAULT_MQTT_CONNECT_TIMEOUT_MS:I = 0xea60

.field public static final DEFAULT_SOCKET_CONNECT_TIMEOUT_MS:I = 0x2710


# direct methods
.method public static builder()Lcom/hivemq/client/mqtt/MqttClientTransportConfigBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Default;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Default;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract extend()Lcom/hivemq/client/mqtt/MqttClientTransportConfigBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getLocalAddress()Ljava/util/Optional;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Ljava/net/InetSocketAddress;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getMqttConnectTimeoutMs()I
.end method

.method public abstract getProxyConfig()Ljava/util/Optional;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/MqttProxyConfig;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getServerAddress()Ljava/net/InetSocketAddress;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getSocketConnectTimeoutMs()I
.end method

.method public abstract getSslConfig()Ljava/util/Optional;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/MqttClientSslConfig;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getWebSocketConfig()Ljava/util/Optional;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/MqttWebSocketConfig;",
            ">;"
        }
    .end annotation
.end method
