.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/BiConsumer;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/b;->a:Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;

    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/b;->a:Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;

    .line 3
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 5
    check-cast p2, Ljava/lang/Throwable;

    .line 7
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;->a(Lcom/hivemq/client/internal/mqtt/handler/MqttChannelInitializer;Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/Throwable;)V

    .line 10
    return-void
.end method
