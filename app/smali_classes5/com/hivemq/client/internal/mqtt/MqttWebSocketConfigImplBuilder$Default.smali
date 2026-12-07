.class public Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Default;
.super Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
.source "MqttWebSocketConfigImplBuilder.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Default"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder<",
        "Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Default;",
        ">;",
        "Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilder;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;-><init>()V

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;-><init>(Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic build()Lcom/hivemq/client/mqtt/MqttWebSocketConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->build()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic handshakeTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;
    .locals 0
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->handshakeTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;

    .line 7
    return-object p1
.end method

.method public bridge synthetic httpHeaders(Ljava/util/Map;)Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;
    .locals 0
    .param p1    # Ljava/util/Map;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->httpHeaders(Ljava/util/Map;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;

    .line 7
    return-object p1
.end method

.method public bridge synthetic queryString(Ljava/lang/String;)Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->queryString(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;

    .line 7
    return-object p1
.end method

.method self()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Default;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method bridge synthetic self()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Default;->self()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Default;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic serverPath(Ljava/lang/String;)Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->serverPath(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;

    .line 7
    return-object p1
.end method

.method public bridge synthetic subprotocol(Ljava/lang/String;)Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->subprotocol(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/MqttWebSocketConfigBuilderBase;

    .line 7
    return-object p1
.end method
