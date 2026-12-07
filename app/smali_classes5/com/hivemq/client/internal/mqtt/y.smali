.class public final synthetic Lcom/hivemq/client/internal/mqtt/y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilderBase;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilderBase;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/y;->a:Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilderBase;

    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/y;->a:Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilderBase;

    .line 3
    check-cast p1, Lcom/hivemq/client/internal/mqtt/lifecycle/MqttClientAutoReconnectImpl;

    .line 5
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilderBase;->automaticReconnect(Lcom/hivemq/client/mqtt/lifecycle/MqttClientAutoReconnect;)Lcom/hivemq/client/internal/mqtt/MqttRxClientBuilderBase;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
