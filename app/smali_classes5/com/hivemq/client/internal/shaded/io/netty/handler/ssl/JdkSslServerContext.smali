.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslContext;
.source "JdkSslServerContext.java"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# direct methods
.method public constructor <init>(Ljava/io/File;Ljava/io/File;)V
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;

    sget-object v7, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkDefaultApplicationProtocolNegotiator;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkDefaultApplicationProtocolNegotiator;

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v1, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v0 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;-><init>(Ljava/security/Provider;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;JJLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;

    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkDefaultApplicationProtocolNegotiator;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkDefaultApplicationProtocolNegotiator;

    const-wide/16 v7, 0x0

    const-wide/16 v9, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;-><init>(Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;JJ)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJ)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/io/File;",
            "Ljava/lang/String;",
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
    const/4 v0, 0x1

    move-object/from16 v1, p6

    .line 7
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslContext;->toNegotiator(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;

    move-result-object v8

    invoke-static {}, Ljava/security/KeyStore;->getDefaultType()Ljava/lang/String;

    move-result-object v13

    const/4 v2, 0x0

    move-object v1, p0

    move-object v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move-wide/from16 v9, p7

    move-wide/from16 v11, p9

    .line 8
    invoke-direct/range {v1 .. v13}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;-><init>(Ljava/security/Provider;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;JJLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;JJ)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/io/File;",
            "Ljava/lang/String;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;",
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
    const/4 v1, 0x0

    .line 9
    invoke-static {}, Ljava/security/KeyStore;->getDefaultType()Ljava/lang/String;

    move-result-object v12

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-wide/from16 v8, p7

    move-wide/from16 v10, p9

    .line 10
    invoke-direct/range {v0 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;-><init>(Ljava/security/Provider;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;JJLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/Iterable;Ljava/lang/Iterable;JJ)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/io/File;",
            "Ljava/lang/String;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;JJ)V"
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
    .line 3
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;

    .line 4
    invoke-static/range {p5 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toApplicationProtocolConfig(Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslContext;->toNegotiator(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;

    move-result-object v7

    .line 5
    invoke-static {}, Ljava/security/KeyStore;->getDefaultType()Ljava/lang/String;

    move-result-object v12

    const/4 v1, 0x0

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-wide/from16 v8, p6

    move-wide/from16 v10, p8

    .line 6
    invoke-direct/range {v0 .. v12}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;-><init>(Ljava/security/Provider;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;JJLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJ)V
    .locals 21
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
    .line 13
    invoke-static/range {p1 .. p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509CertificatesInternal(Ljava/io/File;)[Ljava/security/cert/X509Certificate;

    move-result-object v1

    .line 14
    invoke-static/range {p3 .. p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509CertificatesInternal(Ljava/io/File;)[Ljava/security/cert/X509Certificate;

    move-result-object v3

    invoke-static/range {p4 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toPrivateKeyInternal(Ljava/io/File;Ljava/lang/String;)Ljava/security/PrivateKey;

    move-result-object v4

    const/4 v11, 0x0

    const/4 v0, 0x0

    move-object/from16 v2, p2

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-wide/from16 v7, p10

    move-wide/from16 v9, p12

    .line 15
    invoke-static/range {v0 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;->newSSLContext(Ljava/security/Provider;[Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;JJLjava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object v13

    sget-object v18, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;->NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/4 v14, 0x0

    move-object/from16 v12, p0

    move-object/from16 v15, p7

    move-object/from16 v16, p8

    move-object/from16 v17, p9

    invoke-direct/range {v12 .. v20}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslContext;-><init>(Ljavax/net/ssl/SSLContext;ZLjava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Ljavax/net/ssl/TrustManagerFactory;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;JJ)V
    .locals 21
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
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;",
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
    .line 16
    invoke-static/range {p1 .. p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509CertificatesInternal(Ljava/io/File;)[Ljava/security/cert/X509Certificate;

    move-result-object v1

    .line 17
    invoke-static/range {p3 .. p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509CertificatesInternal(Ljava/io/File;)[Ljava/security/cert/X509Certificate;

    move-result-object v3

    invoke-static/range {p4 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toPrivateKeyInternal(Ljava/io/File;Ljava/lang/String;)Ljava/security/PrivateKey;

    move-result-object v4

    .line 18
    invoke-static {}, Ljava/security/KeyStore;->getDefaultType()Ljava/lang/String;

    move-result-object v11

    const/4 v0, 0x0

    move-object/from16 v2, p2

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-wide/from16 v7, p10

    move-wide/from16 v9, p12

    .line 19
    invoke-static/range {v0 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;->newSSLContext(Ljava/security/Provider;[Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;JJLjava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object v13

    sget-object v18, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;->NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/4 v14, 0x0

    move-object/from16 v12, p0

    move-object/from16 v15, p7

    move-object/from16 v16, p8

    move-object/from16 v17, p9

    invoke-direct/range {v12 .. v20}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslContext;-><init>(Ljavax/net/ssl/SSLContext;ZLjava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;Z)V

    return-void
.end method

.method constructor <init>(Ljava/security/Provider;Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;JJLjava/lang/String;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/security/Provider;",
            "Ljava/io/File;",
            "Ljava/io/File;",
            "Ljava/lang/String;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;",
            "JJ",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 11
    invoke-static/range {p2 .. p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509CertificatesInternal(Ljava/io/File;)[Ljava/security/cert/X509Certificate;

    move-result-object v3

    invoke-static/range {p3 .. p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toPrivateKeyInternal(Ljava/io/File;Ljava/lang/String;)Ljava/security/PrivateKey;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object/from16 v0, p1

    move-object/from16 v5, p4

    move-wide/from16 v7, p8

    move-wide/from16 v9, p10

    move-object/from16 v11, p12

    .line 12
    invoke-static/range {v0 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;->newSSLContext(Ljava/security/Provider;[Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;JJLjava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object v8

    sget-object v13, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;->NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/4 v9, 0x0

    move-object/from16 v7, p0

    move-object/from16 v10, p5

    move-object/from16 v11, p6

    move-object/from16 v12, p7

    invoke-direct/range {v7 .. v15}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslContext;-><init>(Ljavax/net/ssl/SSLContext;ZLjava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;Z)V

    return-void
.end method

.method constructor <init>(Ljava/security/Provider;[Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJLcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;ZLjava/lang/String;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/security/Provider;",
            "[",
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
            "JJ",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;",
            "[",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    move-object v0, p1

    move-object v1, p2

    move-object v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p7

    move-wide/from16 v7, p11

    move-wide/from16 v9, p13

    move-object/from16 v11, p18

    .line 20
    invoke-static/range {v0 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;->newSSLContext(Ljava/security/Provider;[Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;JJLjava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object v1

    const/4 p1, 0x1

    move-object/from16 p2, p10

    .line 21
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslContext;->toNegotiator(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;

    move-result-object v5

    const/4 v2, 0x0

    move-object v0, p0

    move-object/from16 v3, p8

    move-object/from16 v4, p9

    move-object/from16 v6, p15

    move-object/from16 v7, p16

    move/from16 v8, p17

    .line 22
    invoke-direct/range {v0 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslContext;-><init>(Ljavax/net/ssl/SSLContext;ZLjava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkApplicationProtocolNegotiator;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;Z)V

    return-void
.end method

.method private static newSSLContext(Ljava/security/Provider;[Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;JJLjava/lang/String;)Ljavax/net/ssl/SSLContext;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    move-wide/from16 v1, p7

    .line 3
    move-wide/from16 v3, p9

    .line 5
    if-nez p4, :cond_1

    .line 7
    if-eqz p6, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 12
    const-string p1, "key, keyManagerFactory"

    .line 14
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 17
    throw p0

    .line 18
    :cond_1
    :goto_0
    const/4 v5, 0x0

    .line 19
    if-eqz p1, :cond_2

    .line 21
    move-object/from16 v6, p11

    .line 23
    :try_start_0
    invoke-static {p1, p2, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->buildTrustManagerFactory([Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;Ljava/lang/String;)Ljavax/net/ssl/TrustManagerFactory;

    .line 26
    move-result-object p1

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    if-nez p2, :cond_3

    .line 30
    invoke-static {}, Ljavax/net/ssl/TrustManagerFactory;->getDefaultAlgorithm()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Ljavax/net/ssl/TrustManagerFactory;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/TrustManagerFactory;

    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1, v5}, Ljavax/net/ssl/TrustManagerFactory;->init(Ljava/security/KeyStore;)V

    .line 41
    goto :goto_1

    .line 42
    :cond_3
    move-object p1, p2

    .line 43
    :goto_1
    if-eqz p4, :cond_4

    .line 45
    const/4 v7, 0x0

    .line 46
    const/4 v11, 0x0

    .line 47
    move-object v6, p3

    .line 48
    move-object/from16 v8, p4

    .line 50
    move-object/from16 v9, p5

    .line 52
    move-object/from16 v10, p6

    .line 54
    invoke-static/range {v6 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->buildKeyManagerFactory([Ljava/security/cert/X509Certificate;Ljava/lang/String;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/String;)Ljavax/net/ssl/KeyManagerFactory;

    .line 57
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    goto :goto_2

    .line 59
    :cond_4
    move-object/from16 v0, p6

    .line 61
    :goto_2
    const-string v6, "TLS"

    .line 63
    if-nez p0, :cond_5

    .line 65
    :try_start_1
    invoke-static {v6}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 68
    move-result-object p0

    .line 69
    goto :goto_3

    .line 70
    :cond_5
    invoke-static {v6, p0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;Ljava/security/Provider;)Ljavax/net/ssl/SSLContext;

    .line 73
    move-result-object p0

    .line 74
    :goto_3
    invoke-virtual {v0}, Ljavax/net/ssl/KeyManagerFactory;->getKeyManagers()[Ljavax/net/ssl/KeyManager;

    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p1}, Ljavax/net/ssl/TrustManagerFactory;->getTrustManagers()[Ljavax/net/ssl/TrustManager;

    .line 81
    move-result-object p1

    .line 82
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/JdkSslServerContext;->wrapTrustManagerIfNeeded([Ljavax/net/ssl/TrustManager;)[Ljavax/net/ssl/TrustManager;

    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p0, v0, p1, v5}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 89
    invoke-virtual {p0}, Ljavax/net/ssl/SSLContext;->getServerSessionContext()Ljavax/net/ssl/SSLSessionContext;

    .line 92
    move-result-object p1

    .line 93
    const-wide/16 v5, 0x0

    .line 95
    cmp-long v0, v1, v5

    .line 97
    const-wide/32 v7, 0x7fffffff

    .line 100
    if-lez v0, :cond_6

    .line 102
    invoke-static {v1, v2, v7, v8}, Ljava/lang/Math;->min(JJ)J

    .line 105
    move-result-wide v0

    .line 106
    long-to-int v0, v0

    .line 107
    invoke-interface {p1, v0}, Ljavax/net/ssl/SSLSessionContext;->setSessionCacheSize(I)V

    .line 110
    :cond_6
    cmp-long v0, v3, v5

    .line 112
    if-lez v0, :cond_7

    .line 114
    invoke-static {v3, v4, v7, v8}, Ljava/lang/Math;->min(JJ)J

    .line 117
    move-result-wide v0

    .line 118
    long-to-int v0, v0

    .line 119
    invoke-interface {p1, v0}, Ljavax/net/ssl/SSLSessionContext;->setSessionTimeout(I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 122
    :cond_7
    return-object p0

    .line 123
    :catch_0
    move-exception v0

    .line 124
    move-object p0, v0

    .line 125
    instance-of p1, p0, Ljavax/net/ssl/SSLException;

    .line 127
    if-eqz p1, :cond_8

    .line 129
    check-cast p0, Ljavax/net/ssl/SSLException;

    .line 131
    throw p0

    .line 132
    :cond_8
    new-instance p1, Ljavax/net/ssl/SSLException;

    .line 134
    const-string v0, "failed to initialize the server-side SSL context"

    .line 136
    invoke-direct {p1, v0, p0}, Ljavax/net/ssl/SSLException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 139
    throw p1
.end method

.method private static wrapTrustManagerIfNeeded([Ljavax/net/ssl/TrustManager;)[Ljavax/net/ssl/TrustManager;
    .locals 3
    .annotation build Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SuppressJava6Requirement;
        reason = "Guarded by java version check"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x7

    .line 6
    if-lt v0, v1, :cond_1

    .line 8
    const/4 v0, 0x0

    .line 9
    :goto_0
    array-length v1, p0

    .line 10
    if-ge v0, v1, :cond_1

    .line 12
    aget-object v1, p0, v0

    .line 14
    instance-of v2, v1, Ljavax/net/ssl/X509ExtendedTrustManager;

    .line 16
    if-eqz v2, :cond_0

    .line 18
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/EnhancingX509ExtendedTrustManager;

    .line 20
    check-cast v1, Ljavax/net/ssl/X509ExtendedTrustManager;

    .line 22
    invoke-direct {v2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/EnhancingX509ExtendedTrustManager;-><init>(Ljavax/net/ssl/X509TrustManager;)V

    .line 25
    aput-object v2, p0, v0

    .line 27
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-object p0
.end method
