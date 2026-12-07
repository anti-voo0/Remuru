.class public Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;
.super Ljava/lang/Object;
.source "MqttProxyConfigImpl.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttProxyConfig;


# instance fields
.field private final address:Ljava/net/InetSocketAddress;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final handshakeTimeoutMs:I

.field private final password:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final username:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/mqtt/MqttProxyProtocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/MqttProxyProtocol;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/net/InetSocketAddress;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->address:Ljava/net/InetSocketAddress;

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->username:Ljava/lang/String;

    .line 10
    iput-object p4, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->password:Ljava/lang/String;

    .line 12
    iput p5, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->handshakeTimeoutMs:I

    .line 14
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
    instance-of v1, p1, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 15
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 17
    if-ne v1, v3, :cond_2

    .line 19
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->address:Ljava/net/InetSocketAddress;

    .line 21
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->address:Ljava/net/InetSocketAddress;

    .line 23
    invoke-virtual {v1, v3}, Ljava/net/InetSocketAddress;->equals(Ljava/lang/Object;)Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 29
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->username:Ljava/lang/String;

    .line 31
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->username:Ljava/lang/String;

    .line 33
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_2

    .line 39
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->password:Ljava/lang/String;

    .line 41
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->password:Ljava/lang/String;

    .line 43
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_2

    .line 49
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->handshakeTimeoutMs:I

    .line 51
    iget p1, p1, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->handshakeTimeoutMs:I

    .line 53
    if-ne v1, p1, :cond_2

    .line 55
    return v0

    .line 56
    :cond_2
    return v2
.end method

.method public extend()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Default;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Default;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Default;-><init>(Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;)V

    return-object v0
.end method

.method public bridge synthetic extend()Lcom/hivemq/client/mqtt/MqttProxyConfigBuilder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->extend()Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImplBuilder$Default;

    move-result-object v0

    return-object v0
.end method

.method public getAddress()Ljava/net/InetSocketAddress;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->address:Ljava/net/InetSocketAddress;

    .line 3
    return-object v0
.end method

.method public getHandshakeTimeoutMs()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->handshakeTimeoutMs:I

    .line 3
    return v0
.end method

.method public getPassword()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->password:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getProtocol()Lcom/hivemq/client/mqtt/MqttProxyProtocol;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 3
    return-object v0
.end method

.method public getRawPassword()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->password:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public getRawUsername()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->username:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public getUsername()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->username:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->protocol:Lcom/hivemq/client/mqtt/MqttProxyProtocol;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->address:Ljava/net/InetSocketAddress;

    .line 11
    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->username:Ljava/lang/String;

    .line 20
    invoke-static {v0}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 27
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->password:Ljava/lang/String;

    .line 29
    invoke-static {v1}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, v0

    .line 34
    mul-int/lit8 v1, v1, 0x1f

    .line 36
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttProxyConfigImpl;->handshakeTimeoutMs:I

    .line 38
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 41
    move-result v0

    .line 42
    add-int/2addr v0, v1

    .line 43
    return v0
.end method
