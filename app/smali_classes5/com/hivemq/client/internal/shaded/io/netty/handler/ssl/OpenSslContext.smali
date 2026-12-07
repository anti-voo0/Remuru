.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContext;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;
.source "OpenSslContext.java"


# direct methods
.method varargs constructor <init>(Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;I[Ljava/security/cert/Certificate;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;ZZ[Ljava/util/Map$Entry;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;",
            "I[",
            "Ljava/security/cert/Certificate;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;",
            "[",
            "Ljava/lang/String;",
            "ZZ[",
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
    .line 1
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->toNegotiator(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslApplicationProtocolNegotiator;

    move-result-object v3

    const/4 v10, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move/from16 v8, p8

    move/from16 v9, p9

    move-object/from16 v11, p10

    invoke-direct/range {v0 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;-><init>(Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslApplicationProtocolNegotiator;I[Ljava/security/cert/Certificate;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;ZZZ[Ljava/util/Map$Entry;)V

    return-void
.end method

.method varargs constructor <init>(Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslApplicationProtocolNegotiator;I[Ljava/security/cert/Certificate;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;ZZ[Ljava/util/Map$Entry;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslApplicationProtocolNegotiator;",
            "I[",
            "Ljava/security/cert/Certificate;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;",
            "[",
            "Ljava/lang/String;",
            "ZZ[",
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
    const/4 v10, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move/from16 v8, p8

    move/from16 v9, p9

    move-object/from16 v11, p10

    .line 2
    invoke-direct/range {v0 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;-><init>(Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslApplicationProtocolNegotiator;I[Ljava/security/cert/Certificate;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;ZZZ[Ljava/util/Map$Entry;)V

    return-void
.end method


# virtual methods
.method protected final finalize()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 4
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSsl;->releaseIfNeeded(Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;)V

    .line 7
    return-void
.end method

.method final newEngine0(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljava/lang/String;IZ)Ljavax/net/ssl/SSLEngine;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngine;

    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move v4, p3

    .line 7
    move v5, p4

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngine;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;Ljava/lang/String;IZ)V

    .line 11
    return-object v0
.end method
