.class public interface abstract Lcom/hivemq/client/mqtt/MqttWebSocketConfig;
.super Ljava/lang/Object;
.source "MqttWebSocketConfig.java"


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# static fields
.field public static final DEFAULT_HANDSHAKE_TIMEOUT_MS:I = 0x2710

.field public static final DEFAULT_HTTP_HEADERS:Ljava/util/Map;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final DEFAULT_MQTT_SUBPROTOCOL:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final DEFAULT_QUERY_STRING:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final DEFAULT_SERVER_PATH:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, ""

    sput-object v0, Lcom/hivemq/client/mqtt/MqttWebSocketConfig;->DEFAULT_QUERY_STRING:Ljava/lang/String;

    const-string v0, "mqtt"

    sput-object v0, Lcom/hivemq/client/mqtt/MqttWebSocketConfig;->DEFAULT_MQTT_SUBPROTOCOL:Ljava/lang/String;

    const-string v0, ""

    sput-object v0, Lcom/hivemq/client/mqtt/MqttWebSocketConfig;->DEFAULT_SERVER_PATH:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/mqtt/MqttWebSocketConfig;->DEFAULT_HTTP_HEADERS:Ljava/util/Map;

    .line 8
    return-void
.end method

.method public static builder()Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Default;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Default;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract extend()Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getHandshakeTimeoutMs()I
.end method

.method public abstract getHttpHeaders()Ljava/util/Map;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getQueryString()Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getServerPath()Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract getSubprotocol()Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method
