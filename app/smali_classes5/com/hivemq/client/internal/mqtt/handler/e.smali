.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/handler/MqttSession;

.field public final synthetic b:Ljava/lang/Throwable;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/MqttSession;Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/e;->a:Lcom/hivemq/client/internal/mqtt/handler/MqttSession;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/e;->b:Ljava/lang/Throwable;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/e;->a:Lcom/hivemq/client/internal/mqtt/handler/MqttSession;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/e;->b:Ljava/lang/Throwable;

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/MqttSession;->a(Lcom/hivemq/client/internal/mqtt/handler/MqttSession;Ljava/lang/Throwable;)V

    .line 8
    return-void
.end method
