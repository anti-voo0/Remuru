.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$OpenSslClientCertificateCallback;
.super Ljava/lang/Object;
.source "ReferenceCountedOpenSslClientContext.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/CertificateCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "OpenSslClientCertificateCallback"
.end annotation


# instance fields
.field private final engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

.field private final keyManagerHolder:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialManager;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialManager;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$OpenSslClientCertificateCallback;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$OpenSslClientCertificateCallback;->keyManagerHolder:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialManager;

    .line 8
    return-void
.end method

.method private static clientKeyType(B)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p0, v0, :cond_0

    .line 7
    packed-switch p0, :pswitch_data_0

    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :pswitch_0
    const-string p0, "EC_EC"

    .line 14
    return-object p0

    .line 15
    :pswitch_1
    const-string p0, "EC_RSA"

    .line 17
    return-object p0

    .line 18
    :pswitch_2
    const-string p0, "EC"

    .line 20
    return-object p0

    .line 21
    :cond_0
    const-string p0, "DH_RSA"

    .line 23
    return-object p0

    .line 24
    :cond_1
    const-string p0, "RSA"

    .line 26
    return-object p0

    .line 7
    :pswitch_data_0
    .packed-switch 0x40
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static supportedClientKeyTypes([B)Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext;->access$000()Ljava/util/Set;

    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Ljava/util/HashSet;

    .line 10
    array-length v1, p0

    .line 11
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 14
    array-length v1, p0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_2

    .line 18
    aget-byte v3, p0, v2

    .line 20
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$OpenSslClientCertificateCallback;->clientKeyType(B)Ljava/lang/String;

    .line 23
    move-result-object v3

    .line 24
    if-nez v3, :cond_1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 30
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return-object v0
.end method


# virtual methods
.method public handle(J[B[[B)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$OpenSslClientCertificateCallback;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;->get(J)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_0
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$OpenSslClientCertificateCallback;->supportedClientKeyTypes([B)Ljava/util/Set;

    .line 13
    move-result-object p2

    .line 14
    sget-object p3, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    .line 16
    invoke-interface {p2, p3}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 19
    move-result-object p2

    .line 20
    check-cast p2, [Ljava/lang/String;

    .line 22
    if-nez p4, :cond_1

    .line 24
    const/4 p3, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    array-length p3, p4

    .line 27
    new-array p3, p3, [Ljavax/security/auth/x500/X500Principal;

    .line 29
    const/4 v0, 0x0

    .line 30
    :goto_0
    array-length v1, p4

    .line 31
    if-ge v0, v1, :cond_2

    .line 33
    new-instance v1, Ljavax/security/auth/x500/X500Principal;

    .line 35
    aget-object v2, p4, v0

    .line 37
    invoke-direct {v1, v2}, Ljavax/security/auth/x500/X500Principal;-><init>([B)V

    .line 40
    aput-object v1, p3, v0

    .line 42
    add-int/lit8 v0, v0, 0x1

    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception p2

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    :goto_1
    iget-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$OpenSslClientCertificateCallback;->keyManagerHolder:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialManager;

    .line 49
    invoke-virtual {p4, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialManager;->setKeyMaterialClientSide(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;[Ljava/lang/String;[Ljavax/security/auth/x500/X500Principal;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    return-void

    .line 53
    :goto_2
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->initHandshakeException(Ljava/lang/Throwable;)V

    .line 56
    instance-of p1, p2, Ljava/lang/Exception;

    .line 58
    if-eqz p1, :cond_3

    .line 60
    check-cast p2, Ljava/lang/Exception;

    .line 62
    throw p2

    .line 63
    :cond_3
    new-instance p1, Ljavax/net/ssl/SSLException;

    .line 65
    invoke-direct {p1, p2}, Ljavax/net/ssl/SSLException;-><init>(Ljava/lang/Throwable;)V

    .line 68
    throw p1
.end method
