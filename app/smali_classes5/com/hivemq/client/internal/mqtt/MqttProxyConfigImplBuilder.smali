.class public abstract Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
.super Ljava/lang/Object;
.source "MqttProxyConfigImplBuilder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Nested;,
        Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Default;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder<",
        "TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private address:Ljava/net/InetSocketAddress;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private handshakeTimeoutMs:I

.field private host:Ljava/lang/Object;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private password:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private port:I

.field private protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private username:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/hivemq/client/mqtt/MqttProxyConfig;->DEFAULT_PROXY_PROTOCOL:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 3
    const-string v0, "localhost"

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->host:Ljava/lang/Object;

    const/4 v0, -0x1

    .line 4
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->port:I

    const/16 v0, 0x2710

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->handshakeTimeoutMs:I

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    sget-object v0, Lcom/hivemq/client/mqtt/MqttProxyConfig;->DEFAULT_PROXY_PROTOCOL:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 8
    const-string v0, "localhost"

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->host:Ljava/lang/Object;

    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->port:I

    const/16 v0, 0x2710

    .line 10
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->handshakeTimeoutMs:I

    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->getProtocol()Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 12
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->getAddress()Ljava/net/InetSocketAddress;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->address:Ljava/net/InetSocketAddress;

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->getRawUsername()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->username:Ljava/lang/String;

    .line 14
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->getRawPassword()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->password:Ljava/lang/String;

    .line 15
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->getHandshakeTimeoutMs()I

    move-result p1

    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->handshakeTimeoutMs:I

    :cond_0
    return-void
.end method

.method private getAddress()Ljava/net/InetSocketAddress;
    .locals 3
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->address:Ljava/net/InetSocketAddress;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->host:Ljava/lang/Object;

    .line 8
    instance-of v1, v0, Ljava/net/InetAddress;

    .line 10
    if-eqz v1, :cond_1

    .line 12
    new-instance v0, Ljava/net/InetSocketAddress;

    .line 14
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->host:Ljava/lang/Object;

    .line 16
    check-cast v1, Ljava/net/InetAddress;

    .line 18
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->getPort()I

    .line 21
    move-result v2

    .line 22
    invoke-direct {v0, v1, v2}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 25
    return-object v0

    .line 26
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->getPort()I

    .line 31
    move-result v1

    .line 32
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/util/InetSocketAddressUtil;->create(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method private getPort()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->port:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$1;->$SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol:[I

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    move-result v1

    .line 15
    aget v0, v0, v1

    .line 17
    const/4 v1, 0x1

    .line 18
    if-eq v0, v1, :cond_1

    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq v0, v1, :cond_1

    .line 23
    const/16 v0, 0x50

    .line 25
    return v0

    .line 26
    :cond_1
    const/16 v0, 0x438

    .line 28
    return v0
.end method

.method private setProxyHost(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->host:Ljava/lang/Object;

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->address:Ljava/net/InetSocketAddress;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->port:I

    .line 13
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->address:Ljava/net/InetSocketAddress;

    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method public address(Ljava/net/InetSocketAddress;)Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
    .locals 1
    .param p1    # Ljava/net/InetSocketAddress;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/InetSocketAddress;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Proxy address"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/net/InetSocketAddress;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->address:Ljava/net/InetSocketAddress;

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public build()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;
    .locals 6
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 5
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->getAddress()Ljava/net/InetSocketAddress;

    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->username:Ljava/lang/String;

    .line 11
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->password:Ljava/lang/String;

    .line 13
    iget v5, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->handshakeTimeoutMs:I

    .line 15
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;-><init>(Lcom/hivemq/client/mqtt/MqttProxyProtocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;I)V

    .line 18
    return-object v0
.end method

.method public handshakeTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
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
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->handshakeTimeoutMs:I

    .line 24
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public host(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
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
    const-string v0, "Proxy host"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notEmpty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->setProxyHost(Ljava/lang/Object;)V

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public host(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
    .locals 1
    .param p1    # Ljava/net/InetAddress;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/InetAddress;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 3
    const-string v0, "Proxy host"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->setProxyHost(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public password(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
    .locals 0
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
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->password:Ljava/lang/String;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public port(I)Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Proxy port"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->unsignedShort(ILjava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->port:I

    .line 9
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->address:Ljava/net/InetSocketAddress;

    .line 11
    if-eqz p1, :cond_1

    .line 13
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 19
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->host:Ljava/lang/Object;

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->address:Ljava/net/InetSocketAddress;

    .line 24
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->host:Ljava/lang/Object;

    .line 30
    :goto_0
    const/4 p1, 0x0

    .line 31
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->address:Ljava/net/InetSocketAddress;

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;

    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method public protocol(Lcom/hivemq/client/mqtt/MqttProxyProtocol;)Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/MqttProxyProtocol;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttProxyProtocol;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Proxy protocol"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method abstract self()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation
.end method

.method public username(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;
    .locals 0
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
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->username:Ljava/lang/String;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
