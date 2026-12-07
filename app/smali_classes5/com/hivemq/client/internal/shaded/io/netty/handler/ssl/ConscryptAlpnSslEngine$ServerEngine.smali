.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;
.source "ConscryptAlpnSslEngine.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "ServerEngine"
.end annotation


# instance fields
.field private final protocolSelector:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;


# direct methods
.method constructor <init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)V
    .locals 2

    .prologue
    .line 1
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolNegotiator;->protocols()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine;-><init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljava/util/List;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$1;)V

    .line 9
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine$1;

    .line 11
    invoke-direct {p2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine;)V

    .line 14
    invoke-static {p1, p2}, Lorg/conscrypt/Conscrypt;->setHandshakeListener(Ljavax/net/ssl/SSLEngine;Lorg/conscrypt/HandshakeListener;)V

    .line 17
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;->protocolSelectorFactory()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectorFactory;

    .line 20
    move-result-object p1

    .line 21
    new-instance p2, Ljava/util/LinkedHashSet;

    .line 23
    invoke-interface {p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolNegotiator;->protocols()Ljava/util/List;

    .line 26
    move-result-object p3

    .line 27
    invoke-direct {p2, p3}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 30
    invoke-interface {p1, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectorFactory;->newSelector(Ljavax/net/ssl/SSLEngine;Ljava/util/Set;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;

    .line 33
    move-result-object p1

    .line 34
    const-string p2, "protocolSelector"

    .line 36
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;

    .line 42
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine;->protocolSelector:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;

    .line 44
    return-void
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine;->selectProtocol()V

    .line 4
    return-void
.end method

.method private selectProtocol()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->getWrappedEngine()Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lorg/conscrypt/Conscrypt;->getApplicationProtocol(Ljavax/net/ssl/SSLEngine;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ConscryptAlpnSslEngine$ServerEngine;->protocolSelector:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 22
    :goto_0
    invoke-interface {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;->select(Ljava/util/List;)Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    return-void

    .line 26
    :goto_1
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslUtils;->toSSLHandshakeException(Ljava/lang/Throwable;)Ljavax/net/ssl/SSLHandshakeException;

    .line 29
    move-result-object v0

    .line 30
    throw v0
.end method
