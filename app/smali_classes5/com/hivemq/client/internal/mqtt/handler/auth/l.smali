.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/auth/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/Supplier;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;

.field public final synthetic b:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

.field public final synthetic c:Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/l;->a:Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/l;->b:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/l;->c:Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;

    .line 10
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/l;->a:Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/l;->b:Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    .line 5
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/handler/auth/l;->c:Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;

    .line 7
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;->i(Lcom/hivemq/client/internal/mqtt/handler/auth/MqttConnectAuthHandler;Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;Lcom/hivemq/client/internal/mqtt/message/auth/MqttEnhancedAuthBuilder;)Ljava/util/concurrent/CompletableFuture;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
