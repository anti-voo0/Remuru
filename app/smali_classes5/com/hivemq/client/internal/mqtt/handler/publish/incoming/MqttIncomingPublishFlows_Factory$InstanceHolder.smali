.class final Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory$InstanceHolder;
.super Ljava/lang/Object;
.source "MqttIncomingPublishFlows_Factory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "InstanceHolder"
.end annotation


# static fields
.field private static final INSTANCE:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory$InstanceHolder;->INSTANCE:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static synthetic access$000()Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory$InstanceHolder;->INSTANCE:Lcom/hivemq/client/internal/mqtt/handler/publish/incoming/MqttIncomingPublishFlows_Factory;

    .line 3
    return-object v0
.end method
