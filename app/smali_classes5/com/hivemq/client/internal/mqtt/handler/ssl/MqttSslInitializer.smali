.class public final Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslInitializer;
.super Ljava/lang/Object;
.source "MqttSslInitializer.java"


# static fields
.field private static final SSL_HANDLER_NAME:Ljava/lang/String;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "ssl"

    sput-object v0, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslInitializer;->SSL_HANDLER_NAME:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static createSslContext(Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;
    .locals 3
    .param p0    # Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawProtocols()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->forClient()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawTrustManagerFactory()Ljavax/net/ssl/TrustManagerFactory;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManager(Ljavax/net/ssl/TrustManagerFactory;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawKeyManagerFactory()Ljavax/net/ssl/KeyManagerFactory;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljavax/net/ssl/KeyManagerFactory;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    .line 24
    move-result-object v1

    .line 25
    if-nez v0, :cond_0

    .line 27
    const/4 v0, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, 0x0

    .line 30
    new-array v2, v2, [Ljava/lang/String;

    .line 32
    invoke-interface {v0, v2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    check-cast v0, [Ljava/lang/String;

    .line 38
    :goto_0
    invoke-virtual {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->protocols([Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawCipherSuites()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 45
    move-result-object p0

    .line 46
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SupportedCipherSuiteFilter;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SupportedCipherSuiteFilter;

    .line 48
    invoke-virtual {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->ciphers(Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->build()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;

    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static initChannel(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V
    .locals 10
    .param p0    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/function/Consumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ljava/util/function/BiConsumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig;",
            "Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;",
            "Ljava/util/function/Consumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            ">;",
            "Ljava/util/function/BiConsumer<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentTransportConfig()Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/mqtt/MqttClientTransportConfigImpl;->getServerAddress()Ljava/net/InetSocketAddress;

    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->getCurrentSslContext()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;

    .line 12
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    if-nez v1, :cond_0

    .line 15
    :try_start_1
    invoke-static {p2}, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslInitializer;->createSslContext(Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p1, v1}, Lcom/hivemq/client/internal/mqtt/MqttClientConfig;->setCurrentSslContext(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    move-object p1, v0

    .line 25
    move-object v9, p4

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    :try_start_2
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->alloc()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getPort()I

    .line 38
    move-result v3

    .line 39
    invoke-virtual {v1, p1, v2, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->newHandler(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;

    .line 42
    move-result-object v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getHandshakeTimeoutMs()J

    .line 46
    move-result-wide v1

    .line 47
    invoke-virtual {v5, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->setHandshakeTimeoutMillis(J)V

    .line 50
    invoke-virtual {p2}, Lcom/hivemq/client/internal/mqtt/MqttClientSslConfigImpl;->getRawHostnameVerifier()Ljavax/net/ssl/HostnameVerifier;

    .line 53
    move-result-object v7

    .line 54
    if-nez v7, :cond_1

    .line 56
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine()Ljavax/net/ssl/SSLEngine;

    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, Ljavax/net/ssl/SSLEngine;->getSSLParameters()Ljavax/net/ssl/SSLParameters;

    .line 63
    move-result-object p1

    .line 64
    const-string p2, "HTTPS"

    .line 66
    invoke-virtual {p1, p2}, Ljavax/net/ssl/SSLParameters;->setEndpointIdentificationAlgorithm(Ljava/lang/String;)V

    .line 69
    invoke-virtual {v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;->engine()Ljavax/net/ssl/SSLEngine;

    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p2, p1}, Ljavax/net/ssl/SSLEngine;->setSSLParameters(Ljavax/net/ssl/SSLParameters;)V

    .line 76
    :cond_1
    new-instance v4, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;

    .line 78
    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getHostString()Ljava/lang/String;

    .line 81
    move-result-object v6

    .line 82
    move-object v8, p3

    .line 83
    move-object v9, p4

    .line 84
    invoke-direct/range {v4 .. v9}, Lcom/hivemq/client/internal/mqtt/handler/ssl/MqttSslAdapterHandler;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslHandler;Ljava/lang/String;Ljavax/net/ssl/HostnameVerifier;Ljava/util/function/Consumer;Ljava/util/function/BiConsumer;)V

    .line 87
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 90
    move-result-object p0

    .line 91
    const-string p1, "ssl"

    .line 93
    invoke-interface {p0, p1, v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 96
    move-result-object p0

    .line 97
    const-string p1, "ssl.adapter"

    .line 99
    invoke-interface {p0, p1, v4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->addLast(Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 102
    return-void

    .line 103
    :catchall_1
    move-exception v0

    .line 104
    move-object v9, p4

    .line 105
    move-object p1, v0

    .line 106
    :goto_1
    invoke-interface {v9, p0, p1}, Ljava/util/function/BiConsumer;->accept(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 109
    return-void
.end method
