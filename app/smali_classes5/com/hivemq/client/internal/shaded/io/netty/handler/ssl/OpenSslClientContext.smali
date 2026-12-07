.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContext;
.source "OpenSslClientContext.java"


# instance fields
.field private final sessionContext:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;


# direct methods
.method public constructor <init>()V
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v8, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v13}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;-><init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJ)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;-><init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;)V
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    sget-object v8, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p2

    invoke-direct/range {v0 .. v13}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;-><init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJ)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJ)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljavax/net/ssl/TrustManagerFactory;",
            "Ljava/io/File;",
            "Ljava/io/File;",
            "Ljava/lang/String;",
            "Ljavax/net/ssl/KeyManagerFactory;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;",
            "JJ)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 7
    invoke-static/range {p1 .. p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509CertificatesInternal(Ljava/io/File;)[Ljava/security/cert/X509Certificate;

    move-result-object v1

    .line 8
    invoke-static/range {p3 .. p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509CertificatesInternal(Ljava/io/File;)[Ljava/security/cert/X509Certificate;

    move-result-object v3

    invoke-static/range {p4 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toPrivateKeyInternal(Ljava/io/File;Ljava/lang/String;)Ljava/security/PrivateKey;

    move-result-object v4

    .line 9
    invoke-static {}, Ljava/security/KeyStore;->getDefaultType()Ljava/lang/String;

    move-result-object v16

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/util/Map$Entry;

    const/4 v10, 0x0

    const/4 v15, 0x0

    move-object/from16 v2, p2

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-wide/from16 v11, p10

    move-wide/from16 v13, p12

    move-object/from16 v17, v0

    move-object/from16 v0, p0

    .line 10
    invoke-direct/range {v0 .. v17}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;-><init>([Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;[Ljava/lang/String;JJZLjava/lang/String;[Ljava/util/Map$Entry;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJ)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljavax/net/ssl/TrustManagerFactory;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;",
            "JJ)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/4 v6, 0x0

    .line 5
    sget-object v8, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p2

    move-object/from16 v7, p3

    move-object/from16 v9, p4

    move-wide/from16 v10, p5

    move-wide/from16 v12, p7

    invoke-direct/range {v0 .. v13}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;-><init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJ)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJ)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljavax/net/ssl/TrustManagerFactory;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;",
            "JJ)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p2

    move-object/from16 v7, p3

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    move-wide/from16 v10, p6

    move-wide/from16 v12, p8

    .line 6
    invoke-direct/range {v0 .. v13}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;-><init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJ)V

    return-void
.end method

.method public constructor <init>(Ljavax/net/ssl/TrustManagerFactory;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;-><init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;)V

    return-void
.end method

.method varargs constructor <init>([Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;[Ljava/lang/String;JJZLjava/lang/String;[Ljava/util/Map$Entry;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/security/cert/X509Certificate;",
            "Ljavax/net/ssl/TrustManagerFactory;",
            "[",
            "Ljava/security/cert/X509Certificate;",
            "Ljava/security/PrivateKey;",
            "Ljava/lang/String;",
            "Ljavax/net/ssl/KeyManagerFactory;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;",
            "[",
            "Ljava/lang/String;",
            "JJZ",
            "Ljava/lang/String;",
            "[",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 11
    sget-object v7, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;->NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

    const/4 v9, 0x0

    const/4 v5, 0x0

    move-object/from16 v1, p0

    move-object/from16 v6, p3

    move-object/from16 v2, p7

    move-object/from16 v3, p8

    move-object/from16 v4, p9

    move-object/from16 v8, p10

    move/from16 v10, p15

    move-object/from16 v11, p17

    invoke-direct/range {v1 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContext;-><init>(Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;I[Ljava/security/cert/Certificate;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;ZZ[Ljava/util/Map$Entry;)V

    .line 12
    :try_start_0
    invoke-static/range {p3 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;->validateKeyMaterialSupported([Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;)V

    .line 13
    iget-wide v2, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctx:J

    iget-object v4, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    move-object/from16 v5, p1

    move-object/from16 v6, p2

    move-object/from16 v7, p3

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    move-object/from16 v10, p6

    move-wide/from16 v12, p11

    move-wide/from16 v14, p13

    move-object/from16 v11, p16

    invoke-static/range {v1 .. v15}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext;->newSessionContext(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;JLcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;[Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/String;JJ)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;

    move-result-object v0

    iput-object v0, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;->sessionContext:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    .line 14
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->release()Z

    .line 15
    throw v0
.end method


# virtual methods
.method public sessionContext()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;->sessionContext:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;

    return-object v0
.end method

.method public bridge synthetic sessionContext()Ljavax/net/ssl/SSLSessionContext;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientContext;->sessionContext()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;

    move-result-object v0

    return-object v0
.end method
