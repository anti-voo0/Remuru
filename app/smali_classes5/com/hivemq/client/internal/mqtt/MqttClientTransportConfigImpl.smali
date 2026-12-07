.class public Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
.super Ljava/lang/Object;
.source "MqttClientTransportConfigImpl.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttClientTransportConfig;


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field private final localAddress:Ljava/net/InetSocketAddress;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final mqttConnectTimeoutMs:I

.field private final proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final serverAddress:Ljava/net/InetSocketAddress;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final socketConnectTimeoutMs:I

.field private final sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 3
    const-string v1, "localhost"

    .line 5
    const/16 v2, 0x75b

    .line 7
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/util/InetSocketAddressUtil;->create(Ljava/lang/String;I)Ljava/net/InetSocketAddress;

    .line 10
    move-result-object v1

    .line 11
    const/16 v6, 0x2710

    .line 13
    const v7, 0xea60

    .line 16
    const/4 v2, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    invoke-direct/range {v0 .. v7}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;-><init>(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;II)V

    .line 23
    sput-object v0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->DEFAULT:Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 25
    return-void
.end method

.method constructor <init>(Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;II)V
    .locals 0
    .param p1    # Ljava/net/InetSocketAddress;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/net/InetSocketAddress;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p4    # Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->serverAddress:Ljava/net/InetSocketAddress;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->localAddress:Ljava/net/InetSocketAddress;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 10
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 12
    iput-object p5, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 14
    iput p6, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->socketConnectTimeoutMs:I

    .line 16
    iput p7, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->mqttConnectTimeoutMs:I

    .line 18
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->serverAddress:Ljava/net/InetSocketAddress;

    .line 15
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->serverAddress:Ljava/net/InetSocketAddress;

    .line 17
    invoke-virtual {v1, v3}, Ljava/net/InetSocketAddress;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->localAddress:Ljava/net/InetSocketAddress;

    .line 25
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->localAddress:Ljava/net/InetSocketAddress;

    .line 27
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 35
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 37
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 43
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 45
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 47
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_2

    .line 53
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 55
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 57
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_2

    .line 63
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->socketConnectTimeoutMs:I

    .line 65
    iget v3, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->socketConnectTimeoutMs:I

    .line 67
    if-ne v1, v3, :cond_2

    .line 69
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->mqttConnectTimeoutMs:I

    .line 71
    iget p1, p1, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->mqttConnectTimeoutMs:I

    .line 73
    if-ne v1, p1, :cond_2

    .line 75
    return v0

    .line 76
    :cond_2
    return v2
.end method

.method public extend()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Default;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Default;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Default;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;)V

    return-object v0
.end method

.method public bridge synthetic extend()Lcom/hivemq/client/mqtt/MqttClientTransportConfigBuilder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->extend()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImplBuilder$Default;

    move-result-object v0

    return-object v0
.end method

.method public getLocalAddress()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Ljava/net/InetSocketAddress;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->localAddress:Ljava/net/InetSocketAddress;

    .line 3
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getMqttConnectTimeoutMs()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->mqttConnectTimeoutMs:I

    .line 3
    return v0
.end method

.method public getProxyConfig()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/MqttProxyConfig;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 3
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getRawLocalAddress()Ljava/net/InetSocketAddress;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->localAddress:Ljava/net/InetSocketAddress;

    .line 3
    return-object v0
.end method

.method public getRawProxyConfig()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 3
    return-object v0
.end method

.method public getRawSslConfig()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 3
    return-object v0
.end method

.method public getRawWebSocketConfig()Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 3
    return-object v0
.end method

.method public getRemoteAddress()Ljava/net/InetSocketAddress;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->serverAddress:Ljava/net/InetSocketAddress;

    .line 7
    return-object v0

    .line 8
    :cond_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->getAddress()Ljava/net/InetSocketAddress;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public getServerAddress()Ljava/net/InetSocketAddress;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->serverAddress:Ljava/net/InetSocketAddress;

    .line 3
    return-object v0
.end method

.method public getSocketConnectTimeoutMs()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->socketConnectTimeoutMs:I

    .line 3
    return v0
.end method

.method public getSslConfig()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/MqttClientSslConfig;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 3
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getWebSocketConfig()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/MqttWebSocketConfig;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 3
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->serverAddress:Ljava/net/InetSocketAddress;

    .line 3
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->localAddress:Ljava/net/InetSocketAddress;

    .line 12
    invoke-static {v2}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->sslConfig:Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 20
    invoke-static {v0}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->webSocketConfig:Lcom/hivemq/client/internal/mqtt/MqttWebSocketConfigImpl;

    .line 28
    invoke-static {v2}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 31
    move-result v2

    .line 32
    add-int/2addr v2, v0

    .line 33
    mul-int/2addr v2, v1

    .line 34
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->proxyConfig:Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 36
    invoke-static {v0}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 39
    move-result v0

    .line 40
    add-int/2addr v0, v2

    .line 41
    mul-int/2addr v0, v1

    .line 42
    iget v2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->socketConnectTimeoutMs:I

    .line 44
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 47
    move-result v0

    .line 48
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->mqttConnectTimeoutMs:I

    .line 50
    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    .line 53
    move-result v1

    .line 54
    add-int/2addr v1, v0

    .line 55
    return v1
.end method
