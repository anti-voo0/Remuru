.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;
.source "JettyNpnSslEngine.java"


# static fields
.field private static available:Z


# direct methods
.method constructor <init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;-><init>(Ljavax/net/ssl/SSLEngine;)V

    .line 4
    const-string v0, "applicationNegotiator"

    .line 6
    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    if-eqz p3, :cond_0

    .line 11
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;->protocolListenerFactory()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory;

    .line 14
    move-result-object p3

    .line 15
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolNegotiator;->protocols()Ljava/util/List;

    .line 18
    move-result-object v0

    .line 19
    invoke-interface {p3, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory;->newListener(Ljavax/net/ssl/SSLEngine;Ljava/util/List;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListener;

    .line 22
    move-result-object p3

    .line 23
    const-string v0, "protocolListener"

    .line 25
    invoke-static {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    move-result-object p3

    .line 29
    check-cast p3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListener;

    .line 31
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine$1;

    .line 33
    invoke-direct {v0, p0, p3, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListener;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)V

    .line 36
    invoke-static {p1, v0}, Lorg/eclipse/jetty/npn/NextProtoNego;->put(Ljavax/net/ssl/SSLEngine;Lorg/eclipse/jetty/npn/NextProtoNego$Provider;)V

    .line 39
    return-void

    .line 40
    :cond_0
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;->protocolSelectorFactory()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectorFactory;

    .line 43
    move-result-object p3

    .line 44
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 46
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolNegotiator;->protocols()Ljava/util/List;

    .line 49
    move-result-object p2

    .line 50
    invoke-direct {v0, p2}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 53
    invoke-interface {p3, p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectorFactory;->newSelector(Ljavax/net/ssl/SSLEngine;Ljava/util/Set;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;

    .line 56
    move-result-object p2

    .line 57
    const-string p3, "protocolSelector"

    .line 59
    invoke-static {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;

    .line 65
    new-instance p3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine$2;

    .line 67
    invoke-direct {p3, p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine$2;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;)V

    .line 70
    invoke-static {p1, p3}, Lorg/eclipse/jetty/npn/NextProtoNego;->put(Ljavax/net/ssl/SSLEngine;Lorg/eclipse/jetty/npn/NextProtoNego$Provider;)V

    .line 73
    return-void
.end method

.method static isAvailable()Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine;->updateAvailability()V

    .line 4
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine;->available:Z

    .line 6
    return v0
.end method

.method private static updateAvailability()V
    .locals 3

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine;->available:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    const-string v0, "sun.security.ssl.NextProtoNegoExtension"

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-static {v0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 13
    sput-boolean v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyNpnSslEngine;->available:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    :catch_0
    :goto_0
    return-void
.end method


# virtual methods
.method public closeInbound()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->getWrappedEngine()Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lorg/eclipse/jetty/npn/NextProtoNego;->remove(Ljavax/net/ssl/SSLEngine;)Lorg/eclipse/jetty/npn/NextProtoNego$Provider;

    .line 8
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->closeInbound()V

    .line 11
    return-void
.end method

.method public closeOutbound()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->getWrappedEngine()Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lorg/eclipse/jetty/npn/NextProtoNego;->remove(Ljavax/net/ssl/SSLEngine;)Lorg/eclipse/jetty/npn/NextProtoNego$Provider;

    .line 8
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->closeOutbound()V

    .line 11
    return-void
.end method
