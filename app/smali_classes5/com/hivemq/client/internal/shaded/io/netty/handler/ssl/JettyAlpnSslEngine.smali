.class abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;
.source "JettyAlpnSslEngine.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ServerEngine;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ClientEngine;
    }
.end annotation


# static fields
.field private static final available:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;->initAvailable()Z

    .line 4
    move-result v0

    .line 5
    sput-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;->available:Z

    .line 7
    return-void
.end method

.method private constructor <init>(Ljavax/net/ssl/SSLEngine;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslEngine;-><init>(Ljavax/net/ssl/SSLEngine;)V

    return-void
.end method

.method synthetic constructor <init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;-><init>(Ljavax/net/ssl/SSLEngine;)V

    return-void
.end method

.method private static initAvailable()Z
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x8

    .line 7
    if-gt v0, v1, :cond_0

    .line 9
    :try_start_0
    const-string v0, "sun.security.ssl.ALPNExtension"

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-static {v0, v2, v1}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    return v2

    .line 17
    :catchall_0
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method static isAvailable()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;->available:Z

    .line 3
    return v0
.end method

.method static newClientEngine(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ClientEngine;

    .line 3
    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ClientEngine;-><init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)V

    .line 6
    return-object v0
.end method

.method static newServerEngine(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ServerEngine;

    .line 3
    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JettyAlpnSslEngine$ServerEngine;-><init>(Ljavax/net/ssl/SSLEngine;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;)V

    .line 6
    return-object v0
.end method
