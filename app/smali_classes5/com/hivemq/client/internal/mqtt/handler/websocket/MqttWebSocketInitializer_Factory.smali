.class public final Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;
.super Ljava/lang/Object;
.source "MqttWebSocketInitializer_Factory.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/dagger/internal/Factory;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/dagger/internal/Factory<",
        "Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;",
        ">;"
    }
.end annotation


# instance fields
.field private final mqttWebSocketCodecProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;->mqttWebSocketCodecProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 6
    return-void
.end method

.method public static create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;-><init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V

    .line 6
    return-object v0
.end method

.method public static newInstance(Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;)Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;-><init>(Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public get()Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;->mqttWebSocketCodecProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;

    invoke-static {v0}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;->newInstance(Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketCodec;)Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer_Factory;->get()Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketInitializer;

    move-result-object v0

    return-object v0
.end method
