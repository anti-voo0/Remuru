.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/a;->a:Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;

    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/a;->a:Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;

    .line 3
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->d(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 8
    return-void
.end method
