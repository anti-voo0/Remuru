.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ClientEngine;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;
.source "JettyAlpnSslEngine.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "ClientEngine"
.end annotation


# direct methods
.method constructor <init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;-><init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$1;)V

    .line 5
    const-string v0, "applicationNegotiator"

    .line 7
    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;->protocolListenerFactory()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolNegotiator;->protocols()Ljava/util/List;

    .line 17
    move-result-object v1

    .line 18
    invoke-interface {v0, p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory;->newListener(Ljavax/net/ssl/SSLEngine;Ljava/util/List;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListener;

    .line 21
    move-result-object v0

    .line 22
    const-string v1, "protocolListener"

    .line 24
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListener;

    .line 30
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ClientEngine$1;

    .line 32
    invoke-direct {v1, p0, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ClientEngine$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ClientEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListener;)V

    .line 35
    invoke-static {p1, v1}, Lorg/eclipse/jetty/alpn/ALPN;->put(Ljavax/net/ssl/SSLEngine;Lorg/eclipse/jetty/alpn/ALPN$Provider;)V

    .line 38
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
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->getWrappedEngine()Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lorg/eclipse/jetty/alpn/ALPN;->remove(Ljavax/net/ssl/SSLEngine;)Lorg/eclipse/jetty/alpn/ALPN$Provider;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->closeInbound()V

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->closeInbound()V

    .line 16
    throw v0
.end method

.method public closeOutbound()V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->getWrappedEngine()Ljavax/net/ssl/SSLEngine;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lorg/eclipse/jetty/alpn/ALPN;->remove(Ljavax/net/ssl/SSLEngine;)Lorg/eclipse/jetty/alpn/ALPN$Provider;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->closeOutbound()V

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;->closeOutbound()V

    .line 16
    throw v0
.end method
