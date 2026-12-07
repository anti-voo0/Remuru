.class public final synthetic Lcom/hivemq/client/internal/mqtt/handler/websocket/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/BiConsumer;


# instance fields
.field public final synthetic a:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;


# direct methods
.method public synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/a;->a:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/websocket/a;->a:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    .line 3
    check-cast p1, Ljava/lang/String;

    .line 5
    check-cast p2, Ljava/lang/String;

    .line 7
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/mqtt/handler/websocket/MqttWebSocketHttpHeaders;->a(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    return-void
.end method
