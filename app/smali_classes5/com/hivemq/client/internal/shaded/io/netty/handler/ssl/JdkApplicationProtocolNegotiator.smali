.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;
.super Ljava/lang/Object;
.source "JdkApplicationProtocolNegotiator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolNegotiator;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectorFactory;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListener;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelector;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$AllocatorAwareSslEngineWrapperFactory;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$SslEngineWrapperFactory;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# virtual methods
.method public abstract protocolListenerFactory()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory;
.end method

.method public abstract protocolSelectorFactory()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$ProtocolSelectorFactory;
.end method

.method public abstract wrapperFactory()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator$SslEngineWrapperFactory;
.end method
