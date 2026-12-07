.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmConfig;
.super Ljava/lang/Object;
.source "OpenSslCertificateCompressionConfig.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AlgorithmConfig"
.end annotation


# instance fields
.field private final algorithm:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionAlgorithm;

.field private final mode:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmMode;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionAlgorithm;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmMode;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string v0, "algorithm"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionAlgorithm;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmConfig;->algorithm:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionAlgorithm;

    .line 4
    const-string p1, "mode"

    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmMode;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmConfig;->mode:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmMode;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionAlgorithm;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmMode;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionAlgorithm;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmMode;)V

    return-void
.end method


# virtual methods
.method public algorithm()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionAlgorithm;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmConfig;->algorithm:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionAlgorithm;

    .line 3
    return-object v0
.end method

.method public mode()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmMode;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmConfig;->mode:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig$AlgorithmMode;

    .line 3
    return-object v0
.end method
