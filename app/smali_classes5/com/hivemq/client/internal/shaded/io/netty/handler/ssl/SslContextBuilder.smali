.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
.super Ljava/lang/Object;
.source "SslContextBuilder.java"


# static fields
.field private static final EMPTY_ENTRIES:[Ljava/util/Map$Entry;


# instance fields
.field private apn:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

.field private cipherFilter:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;

.field private ciphers:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private clientAuth:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

.field private enableOcsp:Z

.field private final forServer:Z

.field private key:Ljava/security/PrivateKey;

.field private keyCertChain:[Ljava/security/cert/X509Certificate;

.field private keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

.field private keyPassword:Ljava/lang/String;

.field private keyStoreType:Ljava/lang/String;

.field private final options:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private protocols:[Ljava/lang/String;

.field private provider:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;

.field private sessionCacheSize:J

.field private sessionTimeout:J

.field private sslContextProvider:Ljava/security/Provider;

.field private startTls:Z

.field private trustCertCollection:[Ljava/security/cert/X509Certificate;

.field private trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/util/Map$Entry;

    .line 4
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->EMPTY_ENTRIES:[Ljava/util/Map$Entry;

    .line 6
    return-void
.end method

.method private constructor <init>(Z)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->cipherFilter:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;

    .line 8
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;->NONE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->clientAuth:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

    .line 12
    invoke-static {}, Ljava/security/KeyStore;->getDefaultType()Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyStoreType:Ljava/lang/String;

    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 23
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->options:Ljava/util/Map;

    .line 25
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->forServer:Z

    .line 27
    return-void
.end method

.method public static forClient()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;-><init>(Z)V

    .line 7
    return-object v0
.end method

.method public static forServer(Ljava/io/File;Ljava/io/File;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;-><init>(Z)V

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/io/File;Ljava/io/File;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static forServer(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 5
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;-><init>(Z)V

    invoke-virtual {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static forServer(Ljava/io/InputStream;Ljava/io/InputStream;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;-><init>(Z)V

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/io/InputStream;Ljava/io/InputStream;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static forServer(Ljava/io/InputStream;Ljava/io/InputStream;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 6
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;-><init>(Z)V

    invoke-virtual {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/io/InputStream;Ljava/io/InputStream;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static forServer(Ljava/security/PrivateKey;Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/security/PrivateKey;",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/security/cert/X509Certificate;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;"
        }
    .end annotation

    .prologue
    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_X509_CERTIFICATES:[Ljava/security/cert/X509Certificate;

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->toArray(Ljava/lang/Iterable;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/security/cert/X509Certificate;

    invoke-static {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->forServer(Ljava/security/PrivateKey;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static forServer(Ljava/security/PrivateKey;Ljava/lang/String;Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/security/PrivateKey;",
            "Ljava/lang/String;",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/security/cert/X509Certificate;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;"
        }
    .end annotation

    .prologue
    .line 8
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_X509_CERTIFICATES:[Ljava/security/cert/X509Certificate;

    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->toArray(Ljava/lang/Iterable;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/security/cert/X509Certificate;

    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->forServer(Ljava/security/PrivateKey;Ljava/lang/String;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static varargs forServer(Ljava/security/PrivateKey;Ljava/lang/String;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 7
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;-><init>(Z)V

    invoke-virtual {v0, p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/security/PrivateKey;Ljava/lang/String;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static varargs forServer(Ljava/security/PrivateKey;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;-><init>(Z)V

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/security/PrivateKey;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static forServer(Ljavax/net/ssl/KeyManager;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 10
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;-><init>(Z)V

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljavax/net/ssl/KeyManager;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method public static forServer(Ljavax/net/ssl/KeyManagerFactory;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;-><init>(Z)V

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljavax/net/ssl/KeyManagerFactory;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p0

    return-object p0
.end method

.method private static toArray(Ljava/lang/Iterable;[Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+TT;>;[TT;)[TT;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method


# virtual methods
.method public applicationProtocolConfig(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->apn:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 3
    return-object p0
.end method

.method public build()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;
    .locals 24
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->forServer:Z

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->provider:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;

    .line 9
    iget-object v3, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->sslContextProvider:Ljava/security/Provider;

    .line 11
    iget-object v4, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustCertCollection:[Ljava/security/cert/X509Certificate;

    .line 13
    iget-object v5, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;

    .line 15
    iget-object v6, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyCertChain:[Ljava/security/cert/X509Certificate;

    .line 17
    iget-object v7, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->key:Ljava/security/PrivateKey;

    .line 19
    iget-object v8, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyPassword:Ljava/lang/String;

    .line 21
    iget-object v9, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

    .line 23
    iget-object v10, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->ciphers:Ljava/lang/Iterable;

    .line 25
    iget-object v11, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->cipherFilter:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;

    .line 27
    iget-object v12, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->apn:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 29
    iget-wide v13, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->sessionCacheSize:J

    .line 31
    move-object v15, v2

    .line 32
    iget-wide v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->sessionTimeout:J

    .line 34
    move-wide/from16 v16, v1

    .line 36
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->clientAuth:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

    .line 38
    iget-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->protocols:[Ljava/lang/String;

    .line 40
    move-object/from16 v18, v1

    .line 42
    iget-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->startTls:Z

    .line 44
    move/from16 v19, v1

    .line 46
    iget-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->enableOcsp:Z

    .line 48
    move/from16 v20, v1

    .line 50
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyStoreType:Ljava/lang/String;

    .line 52
    move-object/from16 v21, v1

    .line 54
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->options:Ljava/util/Map;

    .line 56
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 59
    move-result-object v1

    .line 60
    move-object/from16 v22, v2

    .line 62
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->EMPTY_ENTRIES:[Ljava/util/Map$Entry;

    .line 64
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->toArray(Ljava/lang/Iterable;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 67
    move-result-object v1

    .line 68
    check-cast v1, [Ljava/util/Map$Entry;

    .line 70
    move-object v2, v15

    .line 71
    move-wide/from16 v15, v16

    .line 73
    move-object/from16 v17, v18

    .line 75
    move-object/from16 v18, v22

    .line 77
    move-object/from16 v22, v1

    .line 79
    invoke-static/range {v2 .. v22}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->newServerContextInternal(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;Ljava/security/Provider;[Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;JJLcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;[Ljava/lang/String;ZZLjava/lang/String;[Ljava/util/Map$Entry;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;

    .line 82
    move-result-object v1

    .line 83
    return-object v1

    .line 84
    :cond_0
    iget-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->provider:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;

    .line 86
    iget-object v3, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->sslContextProvider:Ljava/security/Provider;

    .line 88
    iget-object v4, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustCertCollection:[Ljava/security/cert/X509Certificate;

    .line 90
    iget-object v5, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;

    .line 92
    iget-object v6, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyCertChain:[Ljava/security/cert/X509Certificate;

    .line 94
    iget-object v7, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->key:Ljava/security/PrivateKey;

    .line 96
    iget-object v8, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyPassword:Ljava/lang/String;

    .line 98
    iget-object v9, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

    .line 100
    iget-object v10, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->ciphers:Ljava/lang/Iterable;

    .line 102
    iget-object v11, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->cipherFilter:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;

    .line 104
    iget-object v12, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->apn:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;

    .line 106
    iget-object v13, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->protocols:[Ljava/lang/String;

    .line 108
    iget-wide v14, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->sessionCacheSize:J

    .line 110
    move-object/from16 v16, v2

    .line 112
    iget-wide v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->sessionTimeout:J

    .line 114
    move-wide/from16 v17, v1

    .line 116
    iget-boolean v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->enableOcsp:Z

    .line 118
    iget-object v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyStoreType:Ljava/lang/String;

    .line 120
    move/from16 v19, v1

    .line 122
    iget-object v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->options:Ljava/util/Map;

    .line 124
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 127
    move-result-object v1

    .line 128
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->EMPTY_ENTRIES:[Ljava/util/Map$Entry;

    .line 130
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->toArray(Ljava/lang/Iterable;[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 133
    move-result-object v0

    .line 134
    move-object/from16 v20, v0

    .line 136
    check-cast v20, [Ljava/util/Map$Entry;

    .line 138
    move/from16 v23, v19

    .line 140
    move-object/from16 v19, v2

    .line 142
    move-object/from16 v2, v16

    .line 144
    move-wide/from16 v16, v17

    .line 146
    move/from16 v18, v23

    .line 148
    invoke-static/range {v2 .. v20}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->newClientContextInternal(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;Ljava/security/Provider;[Ljava/security/cert/X509Certificate;Ljavax/net/ssl/TrustManagerFactory;[Ljava/security/cert/X509Certificate;Ljava/security/PrivateKey;Ljava/lang/String;Ljavax/net/ssl/KeyManagerFactory;Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ApplicationProtocolConfig;[Ljava/lang/String;JJZLjava/lang/String;[Ljava/util/Map$Entry;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;

    .line 151
    move-result-object v0

    .line 152
    return-object v0
.end method

.method public ciphers(Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/IdentityCipherSuiteFilter;

    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->ciphers(Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1
.end method

.method public ciphers(Ljava/lang/Iterable;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;"
        }
    .end annotation

    .prologue
    .line 2
    const-string v0, "cipherFilter"

    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;

    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->cipherFilter:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/CipherSuiteFilter;

    .line 3
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->ciphers:Ljava/lang/Iterable;

    return-object p0
.end method

.method public clientAuth(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1

    .prologue
    .line 1
    const-string v0, "clientAuth"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->clientAuth:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ClientAuth;

    .line 11
    return-object p0
.end method

.method public enableOcsp(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->enableOcsp:Z

    .line 3
    return-object p0
.end method

.method public keyManager(Ljava/io/File;Ljava/io/File;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1
.end method

.method public keyManager(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1

    .prologue
    .line 5
    :try_start_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509Certificates(Ljava/io/File;)[Ljava/security/cert/X509Certificate;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 6
    :try_start_1
    invoke-static {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toPrivateKey(Ljava/io/File;Ljava/lang/String;)Ljava/security/PrivateKey;

    move-result-object p2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 7
    invoke-virtual {p0, p2, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/security/PrivateKey;Ljava/lang/String;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    .line 8
    new-instance p3, Ljava/lang/IllegalArgumentException;

    const-string v0, "File does not contain valid private key: "

    .line 9
    invoke-static {v0, p2}, Landroidx/core/content/h;->a(Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;

    move-result-object p2

    .line 10
    invoke-direct {p3, p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p3

    :catch_1
    move-exception p2

    .line 11
    new-instance p3, Ljava/lang/IllegalArgumentException;

    const-string v0, "File does not contain valid certificates: "

    .line 12
    invoke-static {v0, p1}, Landroidx/core/content/h;->a(Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;

    move-result-object p1

    .line 13
    invoke-direct {p3, p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p3
.end method

.method public keyManager(Ljava/io/InputStream;Ljava/io/InputStream;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/io/InputStream;Ljava/io/InputStream;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1
.end method

.method public keyManager(Ljava/io/InputStream;Ljava/io/InputStream;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    .line 22
    :try_start_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509Certificates(Ljava/io/InputStream;)[Ljava/security/cert/X509Certificate;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 23
    :try_start_1
    invoke-static {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toPrivateKey(Ljava/io/InputStream;Ljava/lang/String;)Ljava/security/PrivateKey;

    move-result-object p2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 24
    invoke-virtual {p0, p2, p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/security/PrivateKey;Ljava/lang/String;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    .line 25
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "Input stream does not contain valid private key."

    invoke-direct {p2, p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :catch_1
    move-exception p1

    .line 26
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "Input stream not contain valid certificates."

    invoke-direct {p2, p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public keyManager(Ljava/security/PrivateKey;Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/security/PrivateKey;",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/security/cert/X509Certificate;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;"
        }
    .end annotation

    .prologue
    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_X509_CERTIFICATES:[Ljava/security/cert/X509Certificate;

    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->toArray(Ljava/lang/Iterable;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/security/cert/X509Certificate;

    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/security/PrivateKey;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1
.end method

.method public keyManager(Ljava/security/PrivateKey;Ljava/lang/String;Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/security/PrivateKey;",
            "Ljava/lang/String;",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/security/cert/X509Certificate;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;"
        }
    .end annotation

    .prologue
    .line 38
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_X509_CERTIFICATES:[Ljava/security/cert/X509Certificate;

    invoke-static {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->toArray(Ljava/lang/Iterable;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [Ljava/security/cert/X509Certificate;

    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/security/PrivateKey;Ljava/lang/String;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1
.end method

.method public varargs keyManager(Ljava/security/PrivateKey;Ljava/lang/String;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 5

    .prologue
    .line 27
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->forServer:Z

    if-eqz v0, :cond_0

    .line 28
    const-string v0, "keyCertChain"

    invoke-static {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNonEmpty([Ljava/lang/Object;Ljava/lang/String;)[Ljava/lang/Object;

    .line 29
    const-string v0, "key required for servers"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    :cond_0
    const/4 v0, 0x0

    if-eqz p3, :cond_3

    .line 30
    array-length v1, p3

    if-nez v1, :cond_1

    goto :goto_1

    .line 31
    :cond_1
    array-length v1, p3

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, p3, v2

    .line 32
    const-string v4, "cert"

    invoke-static {v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNullWithIAE(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 33
    :cond_2
    invoke-virtual {p3}, [Ljava/security/cert/X509Certificate;->clone()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [Ljava/security/cert/X509Certificate;

    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyCertChain:[Ljava/security/cert/X509Certificate;

    goto :goto_2

    .line 34
    :cond_3
    :goto_1
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyCertChain:[Ljava/security/cert/X509Certificate;

    .line 35
    :goto_2
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->key:Ljava/security/PrivateKey;

    .line 36
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyPassword:Ljava/lang/String;

    .line 37
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

    return-object p0
.end method

.method public varargs keyManager(Ljava/security/PrivateKey;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManager(Ljava/security/PrivateKey;Ljava/lang/String;[Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1
.end method

.method public keyManager(Ljavax/net/ssl/KeyManager;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 45
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->forServer:Z

    if-eqz v0, :cond_0

    .line 46
    const-string v0, "keyManager required for servers"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    :cond_0
    const/4 v0, 0x0

    if-eqz p1, :cond_1

    .line 47
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/KeyManagerFactoryWrapper;

    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/KeyManagerFactoryWrapper;-><init>(Ljavax/net/ssl/KeyManager;)V

    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

    goto :goto_0

    .line 48
    :cond_1
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

    .line 49
    :goto_0
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyCertChain:[Ljava/security/cert/X509Certificate;

    .line 50
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->key:Ljava/security/PrivateKey;

    .line 51
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyPassword:Ljava/lang/String;

    return-object p0
.end method

.method public keyManager(Ljavax/net/ssl/KeyManagerFactory;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1

    .prologue
    .line 39
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->forServer:Z

    if-eqz v0, :cond_0

    .line 40
    const-string v0, "keyManagerFactory required for servers"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    :cond_0
    const/4 v0, 0x0

    .line 41
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyCertChain:[Ljava/security/cert/X509Certificate;

    .line 42
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->key:Ljava/security/PrivateKey;

    .line 43
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyPassword:Ljava/lang/String;

    .line 44
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyManagerFactory:Ljavax/net/ssl/KeyManagerFactory;

    return-object p0
.end method

.method public keyStoreType(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->keyStoreType:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public option(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
            "TT;>;TT;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->options:Ljava/util/Map;

    .line 5
    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    return-object p0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->options:Ljava/util/Map;

    .line 11
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    return-object p0
.end method

.method public protocols(Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;"
        }
    .end annotation

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_STRINGS:[Ljava/lang/String;

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->toArray(Ljava/lang/Iterable;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->protocols([Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1
.end method

.method public varargs protocols([Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_0
    invoke-virtual {p1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/String;

    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->protocols:[Ljava/lang/String;

    return-object p0
.end method

.method public sessionCacheSize(J)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->sessionCacheSize:J

    .line 3
    return-object p0
.end method

.method public sessionTimeout(J)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->sessionTimeout:J

    .line 3
    return-object p0
.end method

.method public sslContextProvider(Ljava/security/Provider;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->sslContextProvider:Ljava/security/Provider;

    .line 3
    return-object p0
.end method

.method public sslProvider(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->provider:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslProvider;

    .line 3
    return-object p0
.end method

.method public startTls(Z)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->startTls:Z

    .line 3
    return-object p0
.end method

.method public trustManager(Ljava/io/File;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 3

    .prologue
    .line 1
    :try_start_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509Certificates(Ljava/io/File;)[Ljava/security/cert/X509Certificate;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManager([Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception v0

    .line 2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "File does not contain valid certificates: "

    .line 3
    invoke-static {v2, p1}, Landroidx/core/content/h;->a(Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-direct {v1, p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public trustManager(Ljava/io/InputStream;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    .line 9
    :try_start_0
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContext;->toX509Certificates(Ljava/io/InputStream;)[Ljava/security/cert/X509Certificate;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManager([Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Input stream does not contain valid certificates."

    invoke-direct {v0, v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public trustManager(Ljava/lang/Iterable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Ljava/security/cert/X509Certificate;",
            ">;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;"
        }
    .end annotation

    .prologue
    .line 13
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/EmptyArrays;->EMPTY_X509_CERTIFICATES:[Ljava/security/cert/X509Certificate;

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->toArray(Ljava/lang/Iterable;[Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/security/cert/X509Certificate;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManager([Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;

    move-result-object p1

    return-object p1
.end method

.method public trustManager(Ljavax/net/ssl/TrustManager;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 2

    .prologue
    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 16
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/TrustManagerFactoryWrapper;

    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/util/TrustManagerFactoryWrapper;-><init>(Ljavax/net/ssl/TrustManager;)V

    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;

    goto :goto_0

    .line 17
    :cond_0
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;

    .line 18
    :goto_0
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustCertCollection:[Ljava/security/cert/X509Certificate;

    return-object p0
.end method

.method public trustManager(Ljavax/net/ssl/TrustManagerFactory;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustCertCollection:[Ljava/security/cert/X509Certificate;

    .line 15
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;

    return-object p0
.end method

.method public varargs trustManager([Ljava/security/cert/X509Certificate;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;
    .locals 1

    .prologue
    const/4 v0, 0x0

    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1}, [Ljava/security/cert/X509Certificate;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/security/cert/X509Certificate;

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustCertCollection:[Ljava/security/cert/X509Certificate;

    .line 12
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextBuilder;->trustManagerFactory:Ljavax/net/ssl/TrustManagerFactory;

    return-object p0
.end method
