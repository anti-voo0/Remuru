.class public abstract Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
.super Ljava/lang/Object;
.source "MqttClientTransportConfigImplBuilder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Nested;,
        Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Default;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder<",
        "TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private localAddress:Ljava/net/InetSocketAddress;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private mqttConnectTimeoutMs:I

.field private proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private serverAddress:Ljava/net/InetSocketAddress;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private serverHost:Ljava/lang/Object;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private serverPort:I

.field private socketConnectTimeoutMs:I

.field private sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;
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
    const-string v0, "localhost"

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverPort:I

    const/16 v0, 0x2710

    .line 4
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->socketConnectTimeoutMs:I

    const v0, 0xea60

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->mqttConnectTimeoutMs:I

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    const-string v0, "localhost"

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    const/4 v0, -0x1

    .line 8
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverPort:I

    const/16 v0, 0x2710

    .line 9
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->socketConnectTimeoutMs:I

    const v0, 0xea60

    .line 10
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->mqttConnectTimeoutMs:I

    .line 11
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->set(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;)V

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    const-string v0, "localhost"

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    const/4 v0, -0x1

    .line 14
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverPort:I

    const/16 v0, 0x2710

    .line 15
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->socketConnectTimeoutMs:I

    const v0, 0xea60

    .line 16
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->mqttConnectTimeoutMs:I

    .line 17
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    .line 18
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    .line 19
    iget v0, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverPort:I

    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverPort:I

    .line 20
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 21
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 22
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 23
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 24
    iget v0, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->socketConnectTimeoutMs:I

    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->socketConnectTimeoutMs:I

    .line 25
    iget p1, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->mqttConnectTimeoutMs:I

    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->mqttConnectTimeoutMs:I

    return-void
.end method

.method private checkLocalAddress(Ljava/net/InetSocketAddress;)Ljava/net/InetSocketAddress;
    .locals 1
    .param p1    # Ljava/net/InetSocketAddress;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->isUnresolved()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    const-string v0, "Local bind address must not be unresolved."

    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    throw p1
.end method

.method private getLocalPort()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getPort()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method private getServerAddress()Ljava/net/InetSocketAddress;
    .locals 3
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    .line 8
    instance-of v1, v0, Ljava/net/InetAddress;

    .line 10
    if-eqz v1, :cond_1

    .line 12
    new-instance v0, Ljava/net/InetSocketAddress;

    .line 14
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    .line 16
    check-cast v1, Ljava/net/InetAddress;

    .line 18
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->getServerPort()I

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
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->getServerPort()I

    .line 31
    move-result v1

    .line 32
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/util/InetSocketAddressUtil;->create(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method private getServerPort()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverPort:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 9
    if-nez v0, :cond_2

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 13
    if-nez v0, :cond_1

    .line 15
    const/16 v0, 0x75b

    .line 17
    return v0

    .line 18
    :cond_1
    const/16 v0, 0x50

    .line 20
    return v0

    .line 21
    :cond_2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 23
    if-nez v0, :cond_3

    .line 25
    const/16 v0, 0x22b3

    .line 27
    return v0

    .line 28
    :cond_3
    const/16 v0, 0x1bb

    .line 30
    return v0
.end method

.method private removeLocalAddress()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 13
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getPort()I

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 22
    return-void

    .line 23
    :cond_0
    new-instance v0, Ljava/net/InetSocketAddress;

    .line 25
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 27
    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 30
    move-result v1

    .line 31
    invoke-direct {v0, v1}, Ljava/net/InetSocketAddress;-><init>(I)V

    .line 34
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 36
    :cond_1
    return-void
.end method

.method private setServerHost(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    .line 3
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverPort:I

    .line 13
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    .line 16
    :cond_0
    return-void
.end method


# virtual methods
.method buildTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .locals 8
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->getServerAddress()Ljava/net/InetSocketAddress;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 9
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 11
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 13
    iget-object v5, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 15
    iget v6, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->socketConnectTimeoutMs:I

    .line 17
    iget v7, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->mqttConnectTimeoutMs:I

    .line 19
    invoke-direct/range {v0 .. v7}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;-><init>(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;II)V

    .line 22
    return-object v0
.end method

.method public localAddress(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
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
    if-nez p1, :cond_0

    .line 4
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->removeLocalAddress()V

    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, Ljava/net/InetSocketAddress;

    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->getLocalPort()I

    move-result v1

    invoke-direct {v0, p1, v1}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->checkLocalAddress(Ljava/net/InetSocketAddress;)Ljava/net/InetSocketAddress;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 6
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public localAddress(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
    .locals 2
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
    if-nez p1, :cond_0

    .line 7
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->removeLocalAddress()V

    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Ljava/net/InetSocketAddress;

    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->getLocalPort()I

    move-result v1

    invoke-direct {v0, p1, v1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 9
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public localAddress(Ljava/net/InetSocketAddress;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
    .locals 0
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
    if-nez p1, :cond_0

    const/4 p1, 0x0

    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    goto :goto_0

    .line 2
    :cond_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->checkLocalAddress(Ljava/net/InetSocketAddress;)Ljava/net/InetSocketAddress;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 3
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public localPort(I)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
    .locals 3
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TB;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 6
    if-eqz p1, :cond_3

    .line 8
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getPort()I

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_3

    .line 14
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 16
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_0

    .line 22
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance p1, Ljava/net/InetSocketAddress;

    .line 27
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 29
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-direct {p1, v0, v1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 37
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 42
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 44
    if-nez v2, :cond_2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-virtual {v2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 50
    move-result-object v0

    .line 51
    :goto_0
    invoke-direct {v1, v0, p1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 54
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 56
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public mqttConnectTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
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
    const-string v7, "MQTT connect timeout in milliseconds"

    .line 15
    const-wide/16 v3, 0x0

    .line 17
    invoke-static/range {v1 .. v7}, Lcom/hivemq/client/internal/util/Checks;->range(JJJLjava/lang/String;)J

    .line 20
    move-result-wide p1

    .line 21
    long-to-int p1, p1

    .line 22
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->mqttConnectTimeoutMs:I

    .line 24
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public proxyConfig(Lcom/hivemq/client/mqtt/MqttProxyConfig;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/MqttProxyConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttProxyConfig;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    const-string v1, "Proxy config"

    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/util/Checks;->notImplementedOrNull(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public proxyConfig()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Nested;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Nested<",
            "TB;>;"
        }
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Nested;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    new-instance v2, Lcom/hivemq/client/internal/mqtt/m;

    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/m;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;)V

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Nested;-><init>(Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;Ljava/util/function/Function;)V

    return-object v0
.end method

.method abstract self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation
.end method

.method public serverAddress(Ljava/net/InetSocketAddress;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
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
    const-string v0, "Server address"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/net/InetSocketAddress;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public serverHost(Ljava/lang/String;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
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
    const-string v0, "Server host"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notEmpty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->setServerHost(Ljava/lang/Object;)V

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public serverHost(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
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
    const-string v0, "Server host"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->setServerHost(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public serverPort(I)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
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
    const-string v0, "Server port"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->unsignedShort(ILjava/lang/String;)I

    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverPort:I

    .line 9
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    .line 11
    if-eqz p1, :cond_1

    .line 13
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;

    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 19
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    .line 24
    invoke-virtual {p1}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverHost:Ljava/lang/Object;

    .line 30
    :goto_0
    const/4 p1, 0x0

    .line 31
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method set(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getServerAddress()Ljava/net/InetSocketAddress;

    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->serverAddress:Ljava/net/InetSocketAddress;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRawLocalAddress()Ljava/net/InetSocketAddress;

    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->localAddress:Ljava/net/InetSocketAddress;

    .line 13
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRawSslConfig()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 19
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRawWebSocketConfig()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 25
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getRawProxyConfig()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 31
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getSocketConnectTimeoutMs()I

    .line 34
    move-result v0

    .line 35
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->socketConnectTimeoutMs:I

    .line 37
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getMqttConnectTimeoutMs()I

    .line 40
    move-result p1

    .line 41
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->mqttConnectTimeoutMs:I

    .line 43
    return-void
.end method

.method public socketConnectTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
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
    const-string v7, "Socket connect timeout in milliseconds"

    .line 15
    const-wide/16 v3, 0x0

    .line 17
    invoke-static/range {v1 .. v7}, Lcom/hivemq/client/internal/util/Checks;->range(JJJLjava/lang/String;)J

    .line 20
    move-result-wide p1

    .line 21
    long-to-int p1, p1

    .line 22
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->socketConnectTimeoutMs:I

    .line 24
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public sslConfig()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder$Nested;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder$Nested<",
            "TB;>;"
        }
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder$Nested;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    new-instance v2, Lcom/hivemq/client/internal/mqtt/n;

    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/n;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;)V

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder$Nested;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;Ljava/util/function/Function;)V

    return-object v0
.end method

.method public sslConfig(Lcom/hivemq/client/mqtt/MqttClientSslConfig;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/MqttClientSslConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttClientSslConfig;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    const-string v1, "SSL config"

    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/util/Checks;->notImplementedOrNull(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public sslWithDefaultConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->DEFAULT:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 3
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public webSocketConfig(Lcom/hivemq/client/mqtt/MqttWebSocketConfig;)Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
    .locals 2
    .param p1    # Lcom/hivemq/client/mqtt/MqttWebSocketConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttWebSocketConfig;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    const-string v1, "WebSocket config"

    .line 2
    invoke-static {p1, v0, v1}, Lcom/hivemq/client/internal/util/Checks;->notImplementedOrNull(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    move-result-object p1

    return-object p1
.end method

.method public webSocketConfig()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Nested;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Nested<",
            "TB;>;"
        }
    .end annotation

    .prologue
    .line 4
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Nested;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    new-instance v2, Lcom/hivemq/client/internal/mqtt/o;

    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/mqtt/o;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;)V

    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImplBuilder$Nested;-><init>(Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;Ljava/util/function/Function;)V

    return-object v0
.end method

.method public webSocketWithDefaultConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;->DEFAULT:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 3
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
