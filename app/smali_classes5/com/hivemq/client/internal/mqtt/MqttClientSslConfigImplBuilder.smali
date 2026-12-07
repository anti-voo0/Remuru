.class public abstract Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;
.super Ljava/lang/Object;
.source "MqttClientSslConfigImplBuilder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder$Nested;,
        Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder$Default;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder<",
        "TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private cipherSuites:Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private handshakeTimeoutMs:I

.field private hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private protocols:Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x2710

    .line 2
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->handshakeTimeoutMs:I

    .line 3
    sget-object v0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->DEFAULT_HOSTNAME_VERIFIER:Ljavax/net/ssl/HostnameVerifier;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x2710

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->handshakeTimeoutMs:I

    .line 6
    sget-object v0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->DEFAULT_HOSTNAME_VERIFIER:Ljavax/net/ssl/HostnameVerifier;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawKeyManagerFactory()Ljavax/net/ssl/KeyManagerFactory;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawTrustManagerFactory()Ljavax/net/ssl/TrustManagerFactory;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawCipherSuites()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->cipherSuites:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawProtocols()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->protocols:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 11
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getHandshakeTimeoutMs()J

    move-result-wide v0

    long-to-int v0, v0

    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->handshakeTimeoutMs:I

    .line 12
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawHostnameVerifier()Ljavax/net/ssl/HostnameVerifier;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    :cond_0
    return-void
.end method


# virtual methods
.method public build()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;
    .locals 7
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

    .line 5
    iget-object v2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;

    .line 7
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->cipherSuites:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 9
    iget-object v4, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->protocols:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 11
    iget v5, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->handshakeTimeoutMs:I

    .line 13
    iget-object v6, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;-><init>(Ljavax/net/ssl/KeyManagerFactory;Ljavax/net/ssl/TrustManagerFactory;Lcom/hivemq/client/internal/util/collections/ImmutableList;Lcom/hivemq/client/internal/util/collections/ImmutableList;ILjavax/net/ssl/HostnameVerifier;)V

    .line 18
    return-object v0
.end method

.method public cipherSuites(Ljava/util/Collection;)Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)TB;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const-string v0, "Cipher suites"

    .line 7
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->copyOf(Ljava/util/Collection;Ljava/lang/String;)Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 10
    move-result-object p1

    .line 11
    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->cipherSuites:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public handshakeTimeout(JLjava/util/concurrent/TimeUnit;)Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;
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
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->handshakeTimeoutMs:I

    .line 24
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;
    .locals 0
    .param p1    # Ljavax/net/ssl/HostnameVerifier;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/net/ssl/HostnameVerifier;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    sget-object p1, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->DEFAULT_HOSTNAME_VERIFIER:Ljavax/net/ssl/HostnameVerifier;

    .line 5
    :cond_0
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    .line 7
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public keyManagerFactory(Ljavax/net/ssl/KeyManagerFactory;)Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;
    .locals 0
    .param p1    # Ljavax/net/ssl/KeyManagerFactory;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/net/ssl/KeyManagerFactory;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public protocols(Ljava/util/Collection;)Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;
    .locals 1
    .param p1    # Ljava/util/Collection;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)TB;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const-string v0, "Protocols"

    .line 7
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableList;->copyOf(Ljava/util/Collection;Ljava/lang/String;)Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 10
    move-result-object p1

    .line 11
    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->protocols:Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 13
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method abstract self()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation
.end method

.method public trustManagerFactory(Ljavax/net/ssl/TrustManagerFactory;)Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;
    .locals 0
    .param p1    # Ljavax/net/ssl/TrustManagerFactory;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/net/ssl/TrustManagerFactory;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImplBuilder;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
