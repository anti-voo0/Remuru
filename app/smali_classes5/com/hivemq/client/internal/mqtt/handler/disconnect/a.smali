.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/disconnect/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;

.field public final synthetic b:Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

.field public final synthetic c:Lcom/hivemq/client/internal/rx/CompletableFlow;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;Lcom/hivemq/client/internal/rx/CompletableFlow;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/a;->a:Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/a;->b:Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/a;->c:Lcom/hivemq/client/internal/rx/CompletableFlow;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/a;->a:Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/a;->b:Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

    .line 5
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/handler/disconnect/a;->c:Lcom/hivemq/client/internal/rx/CompletableFlow;

    .line 7
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;->f(Lcom/hivemq/client/internal/mqtt/handler/disconnect/MqttDisconnectHandler;Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;Lcom/hivemq/client/internal/rx/CompletableFlow;)V

    .line 10
    return-void
.end method
