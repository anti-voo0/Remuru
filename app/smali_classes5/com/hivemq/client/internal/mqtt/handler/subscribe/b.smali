.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/subscribe/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;

.field public final synthetic b:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;

.field public final synthetic c:Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/b;->a:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/b;->b:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/b;->c:Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/b;->a:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/b;->b:Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;

    .line 5
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/b;->c:Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    .line 7
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;->a(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionFlow;Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;)V

    .line 10
    return-void
.end method
