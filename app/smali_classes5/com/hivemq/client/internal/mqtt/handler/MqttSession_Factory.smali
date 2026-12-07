.class public final Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;
.super Ljava/lang/Object;
.source "MqttSession_Factory.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/dagger/internal/Factory;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/dagger/internal/Factory<",
        "Lcom/hivemq/client/internal/mqtt/handler/MqttSession;",
        ">;"
    }
.end annotation


# instance fields
.field private final incomingQosHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;",
            ">;"
        }
    .end annotation
.end field

.field private final outgoingQosHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;",
            ">;"
        }
    .end annotation
.end field

.field private final subscriptionHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;->subscriptionHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;->incomingQosHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;->outgoingQosHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    .line 10
    return-void
.end method

.method public static create(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/javax/inject/Provider<",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;",
            ">;)",
            "Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;-><init>(Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;Lcom/hivemq/client/internal/shaded/javax/inject/Provider;)V

    .line 6
    return-object v0
.end method

.method public static newInstance(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;)Lcom/hivemq/client/internal/mqtt/handler/MqttSession;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;-><init>(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public get()Lcom/hivemq/client/internal/mqtt/handler/MqttSession;
    .locals 3

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;->subscriptionHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;->incomingQosHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;

    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;->outgoingQosHandlerProvider:Lcom/hivemq/client/internal/shaded/javax/inject/Provider;

    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/javax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;

    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;->newInstance(Lcom/hivemq/client/internal/mqtt/handler/subscribe/MqttSubscriptionHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingQosHandler;Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;)Lcom/hivemq/client/internal/mqtt/handler/MqttSession;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/MqttSession_Factory;->get()Lcom/hivemq/client/internal/mqtt/handler/MqttSession;

    move-result-object v0

    return-object v0
.end method
