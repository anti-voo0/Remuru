.class public abstract Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
.super Ljava/lang/Object;
.source "MqttWebSocketConfigImplBuilder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Nested;,
        Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Default;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder<",
        "TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private handshakeTimeoutMs:I

.field private httpHeaders:Ljava/util/Map;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private queryString:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private serverPath:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private subprotocol:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, ""

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->serverPath:Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->queryString:Ljava/lang/String;

    .line 4
    const-string v0, "mqtt"

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->subprotocol:Ljava/lang/String;

    const/16 v0, 0x2710

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->handshakeTimeoutMs:I

    .line 6
    sget-object v0, Lcom/hivemq/client/mqtt/MqttWebSocketConfig;->DEFAULT_HTTP_HEADERS:Ljava/util/Map;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->httpHeaders:Ljava/util/Map;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    const-string v0, ""

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->serverPath:Ljava/lang/String;

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->queryString:Ljava/lang/String;

    .line 10
    const-string v0, "mqtt"

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->subprotocol:Ljava/lang/String;

    const/16 v0, 0x2710

    .line 11
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->handshakeTimeoutMs:I

    .line 12
    sget-object v0, Lcom/hivemq/client/mqtt/MqttWebSocketConfig;->DEFAULT_HTTP_HEADERS:Ljava/util/Map;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->httpHeaders:Ljava/util/Map;

    if-eqz p1, :cond_0

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->getServerPath()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->serverPath:Ljava/lang/String;

    .line 14
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->getQueryString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->queryString:Ljava/lang/String;

    .line 15
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->getSubprotocol()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->subprotocol:Ljava/lang/String;

    .line 16
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->getHandshakeTimeoutMs()I

    move-result p1

    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->handshakeTimeoutMs:I

    :cond_0
    return-void
.end method


# virtual methods
.method public build()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;
    .locals 6
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->serverPath:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->queryString:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->subprotocol:Ljava/lang/String;

    .line 9
    iget v4, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->handshakeTimeoutMs:I

    .line 11
    iget-object v5, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->httpHeaders:Ljava/util/Map;

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V

    .line 16
    return-object v0
.end method

.method public handshakeTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
    .locals 8
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Time unit"

    .line 3
    invoke-static {p3, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 9
    move-result-wide v1

    .line 10
    const-wide/32 v5, 0x7fffffff

    .line 13
    const-string v7, "Handshake timeout in milliseconds"

    .line 15
    const-wide/16 v3, 0x0

    .line 17
    invoke-static/range {v1 .. v7}, Lcom/hivemq/client/internal/util/Checks;->range(JJJLjava/lang/String;)J

    .line 20
    move-result-wide p1

    .line 21
    long-to-int p1, p1

    .line 22
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->handshakeTimeoutMs:I

    .line 24
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public httpHeaders(Ljava/util/Map;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
    .locals 1
    .param p1    # Ljava/util/Map;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Http headers"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->httpHeaders:Ljava/util/Map;

    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public queryString(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Query string"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->queryString:Ljava/lang/String;

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method abstract self()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation
.end method

.method public serverPath(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Server path"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 9
    const-string v0, "^/+"

    .line 11
    const-string v1, ""

    .line 13
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->serverPath:Ljava/lang/String;

    .line 19
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public subprotocol(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Subprotocol"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/String;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->subprotocol:Ljava/lang/String;

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
