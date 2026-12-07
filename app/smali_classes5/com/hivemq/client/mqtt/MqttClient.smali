.class public interface abstract Lcom/hivemq/client/mqtt/MqttClient;
.super Ljava/lang/Object;
.source "MqttClient.java"


# annotations
.annotation build Lcom/hivemq/client/annotations/DoNotImplement;
.end annotation


# static fields
.field public static final DEFAULT_SERVER_HOST:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final DEFAULT_SERVER_PORT:I = 0x75b

.field public static final DEFAULT_SERVER_PORT_SSL:I = 0x22b3

.field public static final DEFAULT_SERVER_PORT_WEBSOCKET:I = 0x50

.field public static final DEFAULT_SERVER_PORT_WEBSOCKET_SSL:I = 0x1bb


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "localhost"

    sput-object v0, Lcom/hivemq/client/mqtt/MqttClient;->DEFAULT_SERVER_HOST:Ljava/lang/String;

    return-void
.end method

.method public static builder()Lcom/hivemq/client/mqtt/MqttClientBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilderBase$Choose;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilderBase$Choose;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract getConfig()Lcom/hivemq/client/mqtt/MqttClientConfig;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public getState()Lcom/hivemq/client/mqtt/MqttClientState;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/mqtt/MqttClient;->getConfig()Lcom/hivemq/client/mqtt/MqttClientConfig;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/hivemq/client/mqtt/MqttClientConfig;->getState()Lcom/hivemq/client/mqtt/MqttClientState;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
