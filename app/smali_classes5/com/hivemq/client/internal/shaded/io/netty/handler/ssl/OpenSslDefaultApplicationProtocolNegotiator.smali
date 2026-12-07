.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslDefaultApplicationProtocolNegotiator;
.super Ljava/lang/Object;
.source "OpenSslDefaultApplicationProtocolNegotiator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslApplicationProtocolNegotiator;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final config:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "config"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslDefaultApplicationProtocolNegotiator;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 14
    return-void
.end method


# virtual methods
.method public protocol()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslDefaultApplicationProtocolNegotiator;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->protocol()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$Protocol;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public protocols()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslDefaultApplicationProtocolNegotiator;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->supportedProtocols()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public selectedListenerFailureBehavior()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslDefaultApplicationProtocolNegotiator;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->selectedListenerFailureBehavior()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectedListenerFailureBehavior;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public selectorFailureBehavior()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslDefaultApplicationProtocolNegotiator;->config:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;->selectorFailureBehavior()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig$SelectorFailureBehavior;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
