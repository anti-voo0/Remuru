.class public interface abstract Lcom/hivemq/client/mqtt/MqttProxyConfig;
.super Ljava/lang/Object;
.source "MqttProxyConfig.java"


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# static fields
.field public static final DEFAULT_HANDSHAKE_TIMEOUT_MS:I = 0x2710

.field public static final DEFAULT_HTTP_PROXY_PORT:I = 0x50

.field public static final DEFAULT_PROXY_HOST:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final DEFAULT_PROXY_PROTOCOL:Lcom/hivemq/client/mqtt/MqttProxyProtocol;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final DEFAULT_SOCKS_PROXY_PORT:I = 0x438


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "localhost"

    sput-object v0, Lcom/hivemq/client/mqtt/MqttProxyConfig;->DEFAULT_PROXY_HOST:Ljava/lang/String;

    .line 1
    sget-object v0, Lcom/hivemq/client/mqtt/MqttProxyProtocol;->SOCKS_5:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 3
    sput-object v0, Lcom/hivemq/client/mqtt/MqttProxyConfig;->DEFAULT_PROXY_PROTOCOL:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 5
    return-void
.end method

.method public static builder()Lcom/hivemq/client/mqtt/MqttProxyConfigBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Default;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Default;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract extend()Lcom/hivemq/client/mqtt/MqttProxyConfigBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getAddress()Ljava/net/InetSocketAddress;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getHandshakeTimeoutMs()I
.end method

.method public abstract getPassword()Ljava/util/Optional;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getProtocol()Lcom/hivemq/client/mqtt/MqttProxyProtocol;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getUsername()Ljava/util/Optional;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method
