.class public final synthetic Lcom/hivemq/client/internal/mqtt/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/l;->a:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 6
    iput-wide p2, p0, Lcom/hivemq/client/internal/mqtt/l;->b:J

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/l;->a:Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 3
    iget-wide v1, p0, Lcom/hivemq/client/internal/mqtt/l;->b:J

    .line 5
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->a(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;J)V

    .line 8
    return-void
.end method
