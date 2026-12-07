.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;
.source "OpenSslContextOption.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final ASYNC_PRIVATE_KEY_METHOD:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslAsyncPrivateKeyMethod;",
            ">;"
        }
    .end annotation
.end field

.field public static final CERTIFICATE_COMPRESSION_ALGORITHMS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslCertificateCompressionConfig;",
            ">;"
        }
    .end annotation
.end field

.field public static final MAX_CERTIFICATE_LIST_BYTES:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final PRIVATE_KEY_METHOD:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKeyMethod;",
            ">;"
        }
    .end annotation
.end field

.field public static final TLS_FALSE_START:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final USE_TASKS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 3
    const-string v1, "USE_TASKS"

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;-><init>(Ljava/lang/String;)V

    .line 8
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->USE_TASKS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 10
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 12
    const-string v1, "TLS_FALSE_START"

    .line 14
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;-><init>(Ljava/lang/String;)V

    .line 17
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->TLS_FALSE_START:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 19
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 21
    const-string v1, "PRIVATE_KEY_METHOD"

    .line 23
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;-><init>(Ljava/lang/String;)V

    .line 26
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->PRIVATE_KEY_METHOD:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 28
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 30
    const-string v1, "ASYNC_PRIVATE_KEY_METHOD"

    .line 32
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;-><init>(Ljava/lang/String;)V

    .line 35
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->ASYNC_PRIVATE_KEY_METHOD:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 37
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 39
    const-string v1, "CERTIFICATE_COMPRESSION_ALGORITHMS"

    .line 41
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;-><init>(Ljava/lang/String;)V

    .line 44
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->CERTIFICATE_COMPRESSION_ALGORITHMS:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 46
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 48
    const-string v1, "MAX_CERTIFICATE_LIST_BYTES"

    .line 50
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;-><init>(Ljava/lang/String;)V

    .line 53
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;->MAX_CERTIFICATE_LIST_BYTES:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslContextOption;

    .line 55
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/SslContextOption;-><init>(Ljava/lang/String;)V

    .line 4
    return-void
.end method
